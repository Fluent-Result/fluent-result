package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

    class BooleanResult_ToVoidResult_Test {

    @Test
    void toVoidResult_success_shouldCreateEmptyVoidResultWhenTrue() {
        BooleanResult<String> result = BooleanResult.success(true);
        VoidResult<String> voidResult = result.toVoidResult();
        assertThat(voidResult).isSuccess();
    }

    @Test
    void toVoidResult_success_shouldCreateEmptyVoidResultWhenFalse() {
        BooleanResult<String> result = BooleanResult.success(false);
        VoidResult<String> voidResult = result.toVoidResult();
        assertThat(voidResult).isSuccess();
    }

    @Test
    void toVoidResult_error_shouldKeepError() {
        BooleanResult<String> result = BooleanResult.error("Error");
        VoidResult<String> voidResult = result.toVoidResult();
        assertThat(voidResult).hasError("Error");
    }
}
