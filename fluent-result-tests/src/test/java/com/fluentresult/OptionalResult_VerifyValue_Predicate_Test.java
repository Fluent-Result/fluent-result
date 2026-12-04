package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.function.Supplier;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_VerifyValue_Predicate_Test {

    @Test
    void verifyValue_predicate_success_valueVerifiedTrue() {
        OptionalResult<String, String> result =
                OptionalResult.<String, String>success("Success")
                        .verifyValue(val -> val.length() == 7, () -> "Error");
        assertThat(result).hasValue("Success");
    }

    @Test
    void verifyValue_predicate_success_valueVerifiedFalse() {
        OptionalResult<String, String> result =
                OptionalResult.<String, String>success("Success")
                        .verifyValue(val -> val.length() == 5, () -> "Error");
        assertThat(result).hasError("Error");
    }

    @Test
    void verifyValue_predicate_empty_shouldRemainEmpty() {
        OptionalResult<String, String> result =
                OptionalResult.<String, String>empty()
                        .verifyValue(val -> val.length() == 5, () -> "Error");
        assertThat(result).isEmpty();
    }

    @Test
    void verifyValue_predicate_error_shouldKeepOriginalError() {
        OptionalResult<String, String> result =
                OptionalResult.<String, String>error("OriginalError")
                        .verifyValue(val -> val.length() == 5, () -> "Error");
        assertThat(result).hasError("OriginalError");
    }

    @Test
    void verifyValue_predicate_empty_shouldNotRunVerificatorWhenEmpty() {
        OptionalResult.empty().verifyValue(
                val -> {
                    throw new RuntimeException();
                },
                () -> "Error");
    }

    @Test
    void verifyValue_predicate_error_shouldNotRunVerificatorWhenError() {
        OptionalResult.error("OriginalError").verifyValue(
                val -> {
                    throw new RuntimeException();
                },
                () -> "Error");
    }

    @Test
    void verifyValue_predicate_success_nullVerificatorGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verifyValue(null, () -> "ValidationError"))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void verify_success_nullErrorSupplierGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.verifyValue(val -> true, (Supplier<? extends String>) null))
                .isInstanceOf(NullPointerException.class);
    }
}
