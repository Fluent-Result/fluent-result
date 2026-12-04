package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatReplaceEmptyWithResult_Test {

    @Test
    void flatReplaceEmptyWithResult_empty_shouldReturnSupplierValue() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThat(result.flatReplaceEmptyWithResult(() -> Result.success("Success"))).hasValue("Success");
    }

    @Test
    void flatReplaceEmptyWithResult_empty_shouldReturnSupplierError() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThat(result.flatReplaceEmptyWithResult(() -> Result.error("Failed"))).hasError("Failed");
    }

    @Test
    void flatReplaceEmptyWithResult_success_shouldRemainSuccessValue() {
        OptionalResult<String, String> result = OptionalResult.success("Success 1");
        assertThat(result.flatReplaceEmptyWithResult(() -> Result.success("Success 2"))).hasValue("Success 1");
    }

    @Test
    void flatReplaceEmptyWithResult_success_shouldRemainErrorValue() {
        OptionalResult<String, String> result = OptionalResult.error("Failed");
        assertThat(result.flatReplaceEmptyWithResult(() -> Result.error("Success"))).hasError("Failed");
    }

    @Test
    void flatReplaceEmptyWithResult_empty_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThatThrownBy(() -> result.flatReplaceEmptyWithResult(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatReplaceEmptyWithResult_emtpy_nullReturnFromSupplierGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThatThrownBy(() -> result.flatReplaceEmptyWithResult(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
