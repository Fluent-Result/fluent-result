package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class BooleanResult_Verify_Predicate_Test {

    @Test
    void verify_predicate_success_shouldKeepSuccessResultWhenVerifiedTrue() {
        BooleanResult<String> result = BooleanResult.<String>success(false)
                .verify(
                        val -> !val,
                        () -> "ValidationError");
        assertThat(result).isFalse();
    }

    @Test
    void verify_predicate_success_shouldKeepSuccessResultWhenVerifiedTrueFunction() {
        BooleanResult<String> result = BooleanResult.<String>success(false)
                .verify(
                        val -> !val,
                        (b) -> "ValidationError " + b);
        assertThat(result).isFalse();
    }

    @Test
    void verify_predicate_error_shouldSaySelf() {
        BooleanResult<String> result = BooleanResult.error("Error")
                .verify(
                        val -> !val,
                        (b) -> "ValidationError " + b);
        assertThat(result).isError();
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedErrorWhenVerifiedFalse() {
        BooleanResult<String> result = BooleanResult.<String>success(true)
                .verify(
                        val -> !val,
                        () -> "ValidationError");
        assertThat(result).hasError("ValidationError");
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedErrorFunctionWhenVerifiedFalse() {
        BooleanResult<String> result = BooleanResult.<String>success(true)
                .verify(
                        val -> !val,
                        (b) -> "ValidationError " + b);
        assertThat(result).hasError("ValidationError " + true);
    }

    @Test
    void verify_predicate_error_shouldKeepOriginalError() {
        BooleanResult<String> result = BooleanResult.error("Error")
                .verify(
                        val -> fail("Should not run verificator"),
                        () -> "ValidationError");
        assertThat(result).hasError("Error");
    }
}
