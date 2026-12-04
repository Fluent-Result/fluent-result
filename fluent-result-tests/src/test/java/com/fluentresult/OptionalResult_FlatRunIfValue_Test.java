package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatRunIfValue_Test {

    @Test
    void flatRunIfValue_success_shouldReturnUnalteredInstance() {
        assertThat(OptionalResult.success("Success")
                .flatRunIfValue(VoidResult::success))
                .hasValue("Success");
    }

    @Test
    void flatRunIfValue_success_shouldReturnErrorFromVoidResult() {
        assertThat(OptionalResult.success("Success")
                .flatRunIfValue(() -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatRunIfValue_empty_shouldNotRunSupplier() {
        assertThat(OptionalResult.empty()
                .flatRunIfValue(() -> { throw new RuntimeException(); }))
                .isEmpty();
    }

    @Test
    void flatRunIfValue_error_shouldNotRunSupplier() {
        assertThat(OptionalResult.error("Error")
                .flatRunIfValue(() -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatRunIfValue_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatRunIfValue(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatRunIfValue_success_nullValueFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatRunIfValue(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
