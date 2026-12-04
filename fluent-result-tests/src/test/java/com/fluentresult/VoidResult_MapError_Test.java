package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class VoidResult_MapError_Test {

    @Test
    void mapError_success_shouldNotMap() {
        VoidResult<String> result = VoidResult.success();
        assertThat(result.mapError(err -> fail("Should not run"))).isSuccess();
    }

    @Test
    void mapError_error_shouldMapError() {
        VoidResult<String> result = VoidResult.error("Error");
        assertThat(result.mapError(String::length)).hasError(5);
    }

    @Test
    void mapError_error_nullValueFromFunctionGivesNPE() {
        VoidResult<String> result = VoidResult.error("Error");
        assertThatThrownBy(() -> result.mapError(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void mapError_success_nullFunctionGivesNPE() {
        VoidResult<String> result = VoidResult.success();
        assertThatThrownBy(() -> result.mapError(null))
                .isInstanceOf(NullPointerException.class);
    }
}
