package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class VoidResult_FlatRunIfSuccess_Test {

    @Test
    void flatRunIfSuccess_success_shouldReturnUnalteredInstance() {
        assertThat(VoidResult.success()
                .flatRunIfSuccess(VoidResult::success))
                .isSuccess();
    }

    @Test
    void flatRunIfSuccess_success_shouldReturnErrorFromVoidResult() {
        assertThat(VoidResult.success()
                .flatRunIfSuccess(() -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_error_shouldNotRunSupplier() {
        assertThat(VoidResult.error("Error")
                .flatRunIfSuccess(() -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_success_nullFunctionGivesNPE() {
        VoidResult<String> result = VoidResult.success();
        assertThatThrownBy(() -> result.flatRunIfSuccess(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatRunIfSuccess_success_nullValueFromFunctionGivesNPE() {
        VoidResult<String> result = VoidResult.success();
        assertThatThrownBy(() -> result.flatRunIfSuccess(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
