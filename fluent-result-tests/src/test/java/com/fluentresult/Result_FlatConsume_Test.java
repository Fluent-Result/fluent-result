package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_FlatConsume_Test {

    @Test
    void flatConsume_success_shouldReturnUnalteredInstance() {
        assertThat(Result.success("Success")
                .flatConsume(val -> VoidResult.success()))
                .hasValue("Success");
    }

    @Test
    void flatConsume_success_shouldReturnErrorFromVoidResult() {
        assertThat(Result.success("Success")
                .flatConsume(val -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatConsume_error_shouldNotRunSupplier() {
        assertThat(Result.error("Error")
                .flatConsume(val -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatConsume_success_nullFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.flatConsume(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatConsume_success_nullValueFromFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.flatConsume(val -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
