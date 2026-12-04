package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatMapValueWithResult_Test {

    @Test
    void flatMapValueWithResult_success_successfullyMapValue() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>success("Success")
                        .flatMapValueWithResult(val -> Result.success(val.length()));
        assertThat(result).hasValue(7);
    }

    @Test
    void flatMapValueWithResult_success_mapValueToError() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>success("Success")
                        .flatMapValueWithResult(val -> Result.error("Error"));
        assertThat(result).hasError("Error");
    }

    @Test
    void flatMapValueWithResult_empty_shouldRemainEmpty() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>empty()
                        .flatMapValueWithResult(val -> fail("Should not be run"));
        assertThat(result).isEmpty();
    }

    @Test
    void flatMapValueWithResult_error_shouldKeepOriginalError() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>error("OriginalError")
                        .flatMapValueWithResult(val -> fail("Should not be run"));
        assertThat(result).hasError("OriginalError");
    }

    @Test
    void flatMapValue_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatMapValueWithResult(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatMapValue_success_nullReturnFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatMapValueWithResult(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
