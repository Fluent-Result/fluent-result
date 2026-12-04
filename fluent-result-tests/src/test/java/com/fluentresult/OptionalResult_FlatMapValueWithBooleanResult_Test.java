package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatMapValueWithBooleanResult_Test {

    @Test
    void flatMapValueWithBooleanResult_success_successfullyMapValue() {
        OptionalResult<Boolean, String> result =
                OptionalResult.<String, String>success("Success")
                        .flatMapValueWithBooleanResult(val -> BooleanResult.success(val.isEmpty()));
        assertThat(result).hasValue(false);
    }

    @Test
    void flatMapValueWithBooleanResult_empty_notNull() {
        OptionalResult<Integer, String> result = OptionalResult.empty();
        OptionalResult<Boolean, String> flatmapped = result.flatMapValueWithBooleanResult(integer -> BooleanResult.success(integer == 2));
        assertThat(flatmapped).isNotNull();
    }

    @Test
    void flatMapValueWithBooleanResult_error_notNull() {
        OptionalResult<Integer, String> result = OptionalResult.error("Error");
        OptionalResult<Boolean, String> flatmapped = result.flatMapValueWithBooleanResult(integer -> BooleanResult.success(integer == 2));
        assertThat(flatmapped).isNotNull();
    }


}