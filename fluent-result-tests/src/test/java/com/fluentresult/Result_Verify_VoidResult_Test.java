package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_Verify_VoidResult_Test {

    @Test
    void verify_voidResult_success_shouldKeepSuccessResultWhenVoidResultSuccess() {
        Result<String, String> result = Result.<String, String>success("Success")
                .verify(val -> VoidResult.success());
        assertThat(result).hasValue("Success");
    }

    @Test
    void verify_voidResult_success_shouldChangeToErrorWhenVoidResultError() {
        Result<String, String> result = Result.<String, String>success("Success")
                .verify(val -> VoidResult.error("ValidationError"));
        assertThat(result).hasError("ValidationError");
    }

    @Test
    void verify_voidResult_error_shouldKeepOriginalError() {
        Result<String, String> result = Result.<String, String>error("Error")
                .verify(val -> fail("Should not run"));
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_voidResult_success_nullFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.verify(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void verify_voidResult_success_functionReturnsNullGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.verify(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
