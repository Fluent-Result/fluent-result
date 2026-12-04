package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import java.util.function.Supplier;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_Verify_Predicate_Test {

    @Test
    void verify_predicate_success_shouldKeepSuccessResultWhenVerifiedTrue() {
        OptionalResult<String, String> result = OptionalResult.<String, String>success("Success")
                .verify(
                        maybeVal -> maybeVal.map(val -> val.length() == 7).orElse(false),
                        () -> "ValidationError");
        assertThat(result).hasValue("Success");
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedErrorWhenVerifiedFalse() {
        OptionalResult<String, String> result = OptionalResult.<String, String>success("Success")
                .verify(
                        maybeVal -> maybeVal.map(val -> val.length() == 5).orElse(false),
                        () -> "ValidationError");
        assertThat(result).hasError("ValidationError");
    }
    @Test
    void verify_predicate_empty_shouldKeepSuccessResultWhenVerifiedTrue() {
        OptionalResult<String, String> result = OptionalResult.<String, String>empty()
                .verify(
                        Optional::isEmpty,
                        () -> "ValidationError");
        assertThat(result).isEmpty();
    }

    @Test
    void verify_predicate_empty_shouldChangeToProvidedErrorWhenVerifiedFalse() {
        OptionalResult<String, String> result = OptionalResult.<String, String>empty()
                .verify(
                        Optional::isPresent,
                        () -> "ValidationError");
        assertThat(result).hasError("ValidationError");
    }

    @Test
    void verify_predicate_error_shouldKeepOriginalError() {
        OptionalResult<String, String> result = OptionalResult.<String, String>error("Error")
                .verify(
                        maybeVal -> maybeVal.map(val -> val.length() == 5).orElse(false),
                        () -> "ValidationError");
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_error_shouldNotRunVerificatorWhenError() {
        OptionalResult<String, String> result = OptionalResult.<String, String>error("Error")
                .verify(
                        val -> {
                            throw new RuntimeException();
                        },
                        () -> "ValidationError");
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_success_nullVerificatorGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verify(null, () -> "ValidationError"))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void verify_predicate_success_nullErrorSupplierGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verify(val -> true, (Supplier<? extends String>) null))
                .isInstanceOf(NullPointerException.class);
    }
}
