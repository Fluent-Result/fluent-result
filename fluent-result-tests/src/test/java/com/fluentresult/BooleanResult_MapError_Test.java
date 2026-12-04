package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class BooleanResult_MapError_Test {

    @Test
    void mapError_success_shouldNotMap() {
        BooleanResult<String> result = BooleanResult.success(true);
        assertThat(result.mapError(err -> fail("Should not run"))).isTrue();
    }

    @Test
    void mapError_error_shouldMapError() {
        BooleanResult<String> result = BooleanResult.error("Error");
        assertThat(result.mapError(String::length))
                .hasError(5);
    }

    @Test
    void mapError_error_nullValueFromFunctionGivesNPE() {
        BooleanResult<String> result = BooleanResult.error("Error");
        assertThatThrownBy(() -> result.mapError(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void mapError_success_nullFunctionGivesNPE() {
        BooleanResult<String> result = BooleanResult.success(true);
        assertThatThrownBy(() -> result.mapError(null))
                .isInstanceOf(NullPointerException.class);
    }
}
