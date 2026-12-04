package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_MapError_Test {

    @Test
    void mapError_success_shouldNotMap() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.mapError(err -> fail("Should not run"))).hasValue("Success");
    }

    @Test
    void mapError_error_shouldMapError() {
        Result<String, String> result = Result.error("Error");
        assertThat(result.mapError(String::length))
                .hasError(5);
    }

    @Test
    void mapError_error_nullValueFromFunctionGivesNPE() {
        Result<String, String> result = Result.error("Error");
        assertThatThrownBy(() -> result.mapError(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void mapError_success_nullFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.mapError(null))
                .isInstanceOf(NullPointerException.class);
    }
}
