package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.function.Supplier;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class Result_Verify_Predicate_Test {

    @Test
    void verify_predicate_success_shouldKeepSuccessResultWhenVerifiedTrue() {
        Result<String, String> result = Result.<String, String>success("Success")
                .verify(val -> val.length() == 7, () -> "ValidationError");
        assertThat(result).hasValue("Success");
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedErrorWhenVerifiedFalse() {
        Result<String, String> result = Result.<String, String>success("Success")
                .verify(val -> val.length() == 5, () -> "ValidationError");
        assertThat(result).hasError("ValidationError");
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedFunctionErrorWhenVerifiedFalse() {
        Result<String, String> result = Result.<String, String>success("Success")
                .verify(val -> val.length() == 5, (s) -> "ValidationError " + s);
        assertThat(result).hasError("ValidationError Success");
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedFunctionErrorWhenVerifiedTrue() {
        Result<String, String> result = Result.<String, String>success("Success")
                .verify(val -> !val.isEmpty(), (s) -> "ValidationError " + s);
        assertThat(result).isSuccess();
    }

    @Test
    void verify_predicate_error_shouldKeepOriginalError() {
        Result<String, String> result = Result.<String, String>error("Error")
                .verify(val -> val.length() == 5, () -> "ValidationError");
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_error_function_shouldKeepOriginalError() {
        Result<String, String> result = Result.<String, String>error("Error")
                .verify(val -> val.length() == 5, (s) -> "ValidationError " + s);
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_error_shouldNotRunVerificatorWhenError() {
        Result<String, String> result = Result.<String, String>error("Error")
                .verify(
                        val -> {
                            throw new RuntimeException();
                        },
                        () -> "ValidationError");
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_success_nullVerificatorGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.verify(null, () -> "ValidationError"))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void verify_predicate_success_nullErrorSupplierGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.verify(val -> true, (Supplier<String>) null))
                .isInstanceOf(NullPointerException.class);
    }
}
