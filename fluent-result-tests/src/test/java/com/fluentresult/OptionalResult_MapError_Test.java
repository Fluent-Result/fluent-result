package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_MapError_Test {

    @Test
    void map_success_shouldNotMap() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThat(result.mapError(err -> fail("Should not run"))).hasValue("Success");
    }

    @Test
    void map_empty_shouldNotMap() {
        OptionalResult<String, String> result = OptionalResult.empty();
        assertThat(result.mapError(err -> fail("Should not run"))).isEmpty();
    }

    @Test
    void map_error_shouldMapError() {
        OptionalResult<String, String> result = OptionalResult.error("Error");
        assertThat(result.mapError(String::length)).hasError(5);
    }

    @Test
    void map_error_nullValueFromFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.error("Error");
        assertThatThrownBy(() -> result.mapError(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void map_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.mapError(null))
                .isInstanceOf(NullPointerException.class);
    }
}
