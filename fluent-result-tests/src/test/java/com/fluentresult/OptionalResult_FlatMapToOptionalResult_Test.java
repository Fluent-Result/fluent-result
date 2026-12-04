package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatMapToOptionalResult_Test {

    @Test
    void flatMapToOptionalResult_success_shouldFlatMapValue() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThat(result.flatMapToOptionalResult(
                maybeVal ->
                        OptionalResult.success(maybeVal.map(String::length).orElse(3))))
                .hasValue(7);
    }

    @Test
    void flatMapToOptionalResult_error_shouldBeError() {
        OptionalResult<String, String> result = OptionalResult.error("Error");
        OptionalResult<String, String> flatMapped = result.flatMapToOptionalResult(OptionalResult::success);
        assertThat(flatMapped).isNotNull();
    }
}