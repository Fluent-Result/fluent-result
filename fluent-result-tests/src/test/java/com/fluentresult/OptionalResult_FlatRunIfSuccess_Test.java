package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatRunIfSuccess_Test {

    @Test
    void flatRunIfSuccess_success_shouldReturnUnalteredInstance() {
        assertThat(OptionalResult.success("Success")
                .flatRunIfSuccess(VoidResult::success))
                .hasValue("Success");
    }

    @Test
    void flatRunIfSuccess_success_shouldReturnErrorFromVoidResult() {
        assertThat(OptionalResult.success("Success")
                .flatRunIfSuccess(() -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_empty_shouldReturnUnalteredInstance() {
        assertThat(OptionalResult.empty()
                .flatRunIfSuccess(VoidResult::success))
                .isEmpty();
    }

    @Test
    void flatRunIfSuccess_empty_shouldReturnErrorFromVoidResult() {
        assertThat(OptionalResult.empty()
                .flatRunIfSuccess(() -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_error_shouldNotRunSupplier() {
        assertThat(OptionalResult.error("Error")
                .flatRunIfSuccess(() -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatRunIfSuccess(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatRunIfSuccess_success_nullValueFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.flatRunIfSuccess(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
