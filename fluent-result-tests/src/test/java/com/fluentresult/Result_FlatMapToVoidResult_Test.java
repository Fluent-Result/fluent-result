package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class Result_FlatMapToVoidResult_Test {

    @Test
    void flatMapToVoidResult_success_shouldFlatMapValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.flatMapToVoidResult(val -> VoidResult.success()))
                .isSuccess();
    }

    @Test
    void flatMapToVoidResult_error_notNull() {
        VoidResult<String> result = Result.error("Error")
                .flatMapToVoidResult(o -> VoidResult.success());
        assertThat(result).isNotNull();
    }
}