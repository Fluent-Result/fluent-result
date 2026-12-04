package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class BooleanResult_FlatRunIfSuccess_Test {

    @Test
    void flatRunIfSuccess_success_shouldReturnUnalteredInstance() {
       assertThat(BooleanResult.successTrue()
                .flatRunIfSuccess(VoidResult::success))
                .isTrue();
    }

    @Test
    void flatRunIfSuccess_success_shouldReturnErrorFromVoidResult() {
        assertThat(BooleanResult.successTrue()
                .flatRunIfSuccess(() -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_error_shouldNotRunSupplier() {
        assertThat(BooleanResult.error("Error")
                .flatRunIfSuccess(() -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_success_nullFunctionGivesNPE() {
        BooleanResult<String> result = BooleanResult.successTrue();
        assertThatThrownBy(() -> result.flatRunIfSuccess(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatRunIfSuccess_success_nullValueFromFunctionGivesNPE() {
        BooleanResult<String> result = BooleanResult.successTrue();
        assertThatThrownBy(() -> result.flatRunIfSuccess(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
