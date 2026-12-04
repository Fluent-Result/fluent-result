package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_FlatRunIfSuccess_Test {

    @Test
    void flatRunIfSuccess_success_shouldReturnUnalteredInstance() {
        assertThat(Result.success("Success")
                .flatRunIfSuccess(VoidResult::success))
                .hasValue("Success");
    }

    @Test
    void flatRunIfSuccess_success_shouldReturnErrorFromVoidResult() {
        assertThat(Result.success("Success")
                .flatRunIfSuccess(() -> VoidResult.error("Error")))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_error_shouldNotRunSupplier() {
        assertThat(Result.error("Error")
                .flatRunIfSuccess(() -> { throw new RuntimeException(); }))
                .hasError("Error");
    }

    @Test
    void flatRunIfSuccess_success_nullFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.flatRunIfSuccess(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatRunIfSuccess_success_nullValueFromFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.flatRunIfSuccess(() -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
