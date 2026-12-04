package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class BooleanResult_FlatMapToVoidResult_Test {

    @Test
    void flatMapToVoidResult_success_shouldFlatMapValue() {
        assertThat(BooleanResult.success(false)
                .flatMapToVoidResult(val -> VoidResult.success()))
                .isSuccess();
    }

    @Test
    void flatMap_error_shouldNotMapValue() {
        VoidResult<String> result = BooleanResult.error("Error")
                .flatMapToVoidResult(value -> VoidResult.success());
        assertThat(result).isNotNull();
    }
}