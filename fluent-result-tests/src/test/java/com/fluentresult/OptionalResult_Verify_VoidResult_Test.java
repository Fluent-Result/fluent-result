package com.fluentresult;

import org.junit.jupiter.api.Test;


import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_Verify_VoidResult_Test {

    @Test
    void verify_voidResult_success_shouldKeepSuccessResultWhenVoidResultSuccess() {
        OptionalResult<String, String> result = OptionalResult.<String, String>success("Success")
                .verify(val -> VoidResult.success());
        assertThat(result).hasValue("Success");
    }

    @Test
    void verify_voidResult_empty_shouldKeepSuccessResultWhenVoidResultSuccess() {
        OptionalResult<String, String> result = OptionalResult.<String, String>empty()
                .verify(val -> VoidResult.success());
        assertThat(result).isEmpty();
    }

    @Test
    void verify_voidResult_success_shouldChangeToErrorWhenVoidResultError() {
        OptionalResult<String, String> result = OptionalResult.<String, String>success("Success")
                .verify(val -> VoidResult.error("ValidationError"));
        assertThat(result).hasError("ValidationError");
    }

    @Test
    void verify_voidResult_error_shouldKeepOriginalError() {
        OptionalResult<String, String> result = OptionalResult.<String, String>error("Error")
                .verify(val -> fail("Should not be run"));
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_voidResult_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verify(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void verify_voidResult_success_functionReturnNullGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verify(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
