package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatReplaceEmpty_Test {

    @Test
    void flatReplaceEmpty_empty_shouldReturnSupplierValue() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThat(result.flatReplaceEmpty(() -> OptionalResult.success("Success"))).hasValue("Success");
    }

    @Test
    void flatReplaceEmpty_empty_shouldReturnSupplierError() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThat(result.flatReplaceEmpty(() -> OptionalResult.error("Failed"))).hasError("Failed");
    }

    @Test
    void flatReplaceEmpty_success_shouldRemainSuccessValue() {
        OptionalResult<String, String> result = OptionalResult.success("Success 1");
        assertThat(result.flatReplaceEmpty(() -> OptionalResult.success("Success 2"))).hasValue("Success 1");
    }

    @Test
    void flatReplaceEmpty_success_shouldRemainErrorValue() {
        OptionalResult<String, String> result = OptionalResult.error("Failed");
        assertThat(result.flatReplaceEmpty(() -> OptionalResult.success("Success"))).hasError("Failed");
    }

    @Test
    void flatReplaceEmpty_empty_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThatThrownBy(() -> result.flatReplaceEmpty(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatReplaceEmpty_emtpy_nullReturnFromSupplierGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThatThrownBy(() -> result.flatReplaceEmpty(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
