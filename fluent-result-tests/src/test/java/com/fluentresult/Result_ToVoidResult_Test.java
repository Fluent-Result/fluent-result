package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class Result_ToVoidResult_Test {

    @Test
    void toVoidResult_success_shouldCreateEmptyVoidResult() {
        Result<String, String> result = Result.success("Success");
        VoidResult<String> voidResult = result.toVoidResult();
        assertThat(voidResult).isSuccess();
    }

    @Test
    void toVoidResult_error_shouldKeepError() {
        Result<String, String> result = Result.error("Error");
        VoidResult<String> voidResult = result.toVoidResult();
        assertThat(voidResult).hasError("Error");
    }
}
