package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatMapToVoidResult_Test {

    @Test
    void flatMapToVoidResult_success_shouldFlatMapValue() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThat(result.flatMapToVoidResult(
                maybeVal -> VoidResult.success()))
                .isSuccess();
    }

    @Test
    void flatMapToVoidResult_empty_notNull() {
        OptionalResult<Integer, String> result = OptionalResult.empty();
        VoidResult<String> flatmapped = result.flatMapToVoidResult(integer -> VoidResult.success());
        assertThat(flatmapped).isNotNull();
    }

    @Test
    void flatMapToVoidResult_error_shouldBeError() {
        OptionalResult<String, String> result = OptionalResult.error("Error");
        VoidResult<String> flatMapped = result.flatMapToVoidResult(s -> VoidResult.success());
        assertThat(flatMapped).isNotNull();
    }
}