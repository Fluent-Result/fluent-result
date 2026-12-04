package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatConsume_Test {

    @Test
    void flatConsume_success_shouldReturnUnalteredInstance() {
        assertThat(OptionalResult.success("Success")
                .flatConsume(val -> VoidResult.success()))
                .hasValue("Success");
    }

    @Test
    void flatConsume_success_shouldReturnErrorFromVoidResult() {
        assertThat(OptionalResult.success("Success")
                .flatConsume(val -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatConsume_empty_shouldReturnUnalteredInstance() {
        assertThat(OptionalResult.empty()
                .flatConsume(val -> VoidResult.success()))
                .isEmpty();
    }

    @Test
    void flatConsume_empty_shouldReturnErrorFromVoidResult() {
        assertThat(OptionalResult.empty()
                .flatConsume(val -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatConsume_error_shouldNotRunSupplier() {
        assertThat(OptionalResult.error("Error")
                .flatConsume(val -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatConsume_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatConsume(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatConsume_success_nullValueFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatConsume(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
