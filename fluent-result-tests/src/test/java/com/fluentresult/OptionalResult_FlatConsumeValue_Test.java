package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatConsumeValue_Test {

    @Test
    void flatConsumeValue_success_shouldReturnUnalteredInstance() {
        assertThat(OptionalResult.success("Success")
                .flatConsumeValue(val -> VoidResult.success()))
                .hasValue("Success");
    }

    @Test
    void flatConsumeValue_success_shouldReturnErrorFromVoidResult() {
        assertThat(OptionalResult.success("Success")
                .flatConsumeValue(val -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatConsumeValue_empty_shouldNotRunSupplier() {
        assertThat(OptionalResult.empty()
                .flatConsumeValue(val -> { throw new RuntimeException(); }))
                .isEmpty();
    }

    @Test
    void flatConsumeValue_error_shouldNotRunSupplier() {
        assertThat(OptionalResult.error("Error")
                .flatConsumeValue(val -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatConsumeValue_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatConsumeValue(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatConsumeValue_success_nullValueFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatConsumeValue(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
