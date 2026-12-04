package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatMapValueWithOptionalResult_Test {

    @Test
    void flatMapValueWithOptionalResult_success_successfullyMapValue() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>success("Success")
                        .flatMapValueWithOptionalResult(val ->
                                OptionalResult.success(val.length()));
        assertThat(result).hasValue(7);
    }

    @Test
    void flatMapValueWithOptionalResult_success_mapValueToEmpty() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>success("Success")
                        .flatMapValueWithOptionalResult(val -> OptionalResult.empty());
        assertThat(result).isEmpty();
    }

    @Test
    void flatMapValueWithOptionalResult_success_mapValueToError() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>success("Success")
                        .flatMapValueWithOptionalResult(val -> OptionalResult.error("Error"));
        assertThat(result).hasError("Error");
    }

    @Test
    void flatMapValueWithOptionalResult_empty_shouldRemainEmpty() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>empty()
                        .flatMapValueWithOptionalResult(val -> fail("Should not be run"));
        assertThat(result).isEmpty();
    }

    @Test
    void flatMapValueWithOptionalResult_error_shouldKeepOriginalError() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>error("OriginalError")
                        .flatMapValueWithOptionalResult(val -> fail("Should not be run"));
        assertThat(result).hasError("OriginalError");
    }

    @Test
    void flatMapValue_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatMapValueWithOptionalResult(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatMapValue_success_nullReturnFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatMapValueWithOptionalResult(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatMapToOptional_empty_successfullyMapValue() {
        OptionalResult<Integer, String> result = OptionalResult.empty();
        OptionalResult<Integer, String> flatmapped = result
                .flatMapToOptionalResult(integer -> OptionalResult.success(123));
        assertThat(flatmapped).isNotNull();
        switch (flatmapped) {
            case OptionalResult.Empty<Integer, String> v -> {
                fail("Expected value");
            }
            case OptionalResult.Error<Integer, String> v -> {
                fail("Expected value");
            }
            case OptionalResult.Value<Integer, String>(Integer value) -> {
                assertThat(value).isEqualTo(123);
            }
        }
    }
}