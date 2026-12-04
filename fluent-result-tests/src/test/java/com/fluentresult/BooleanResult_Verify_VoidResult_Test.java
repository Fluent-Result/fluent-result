package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.fail;

class BooleanResult_Verify_VoidResult_Test {

    @Test
    void verify_voidResult_success_shouldKeepSuccessResultWhenVoidResultSuccess() {
        BooleanResult<String> result = BooleanResult.<String>success(false)
                .verify(val -> VoidResult.success());
        assertThat(result).isFalse();
    }

    @Test
    void verify_voidResult_success_shouldChangeToErrorWhenVoidResultError() {
        BooleanResult<String> result = BooleanResult.<String>success(true)
                .verify(val -> VoidResult.error("ValidationError"));
        assertThat(result).hasError("ValidationError");
    }

    @Test
    void verify_voidResult_error_shouldKeepOriginalError() {
        BooleanResult<String> result = BooleanResult.error("Error")
                .verify(val -> fail("Should not run"));
        assertThat(result).hasError("Error");
    }
}
