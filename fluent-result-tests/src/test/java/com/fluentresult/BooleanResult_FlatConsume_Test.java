package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class BooleanResult_FlatConsume_Test {

    @Test
    void flatConsume_success_shouldReturnUnalteredInstance() {
       assertThat(BooleanResult.successTrue()
                .flatConsume(val -> VoidResult.success()))
                .isTrue();
    }

    @Test
    void flatConsume_success_shouldReturnErrorFromVoidResult() {
        assertThat(BooleanResult.successTrue()
                .flatConsume(val -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatConsume_error_shouldNotRunSupplier() {
        assertThat(BooleanResult.error("Error")
                .flatConsume(val -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatConsume_success_nullFunctionGivesNPE() {
        BooleanResult<String> result = BooleanResult.successTrue();
        assertThatThrownBy(() -> result.flatConsume(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatConsume_success_nullValueFromFunctionGivesNPE() {
        BooleanResult<String> result = BooleanResult.successTrue();
        assertThatThrownBy(() -> result.flatConsume(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
