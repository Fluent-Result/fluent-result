package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_Verify_Predicate_Error_Function_Test {

    @Test
    void verify_predicate_success_shouldKeepSuccessResultWhenVerifiedTrue() {
        OptionalResult<String, String> result = OptionalResult.<String, String>success("Success")
                .verify(
                        maybeVal -> maybeVal.map(val -> val.length() == 7).orElse(false),
                        (s) -> "ValidationError " + s);
        assertThat(result).hasValue("Success");
    }

    @Test
    void verify_predicate_success_shouldChangeToProvidedErrorWhenVerifiedFalse() {
        OptionalResult<String, String> result = OptionalResult.<String, String>success("Success")
                .verify(
                        maybeVal -> maybeVal.map(val -> val.length() == 5).orElse(false),
                        (s) -> "ValidationError " + s);
        assertThat(result).hasError("ValidationError Optional[Success]");
    }

    @Test
    void verify_predicate_error_shouldKeepOriginalError() {
        OptionalResult<String, String> result = OptionalResult.<String, String>error("Error")
                .verify(
                        maybeVal -> maybeVal.map(val -> val.length() == 5).orElse(false),
                        (s) -> "ValidationError " + s);
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_error_shouldNotRunVerificatorWhenError() {
        OptionalResult<String, String> result = OptionalResult.<String, String>error("Error")
                .verify(
                        val -> {
                            throw new RuntimeException();
                        },
                        (s) -> "ValidationError " + s);
        assertThat(result).hasError("Error");
    }

    @Test
    void verify_predicate_success_nullVerificatorGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verify(null, (s) -> "ValidationError " + s))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void verify_predicate_success_nullErrorSupplierGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verify(val -> true, (Function<Optional<String>, ? extends String>)  null))
                .isInstanceOf(NullPointerException.class);
    }
}