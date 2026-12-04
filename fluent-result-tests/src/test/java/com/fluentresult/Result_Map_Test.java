package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_Map_Test {

    @Test
    void map_success_shouldMapValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.map(String::length)).hasValue(7);
    }

    @Test
    void map_error_shouldNotMap() {
        Result<String, String> result = Result.error("Error");
        assertThat(result.map(val -> fail("Should not be run")))
                .hasError("Error");
    }

    @Test
    void map_success_nullValueFromFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.map(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void map_error_nullFunctionGivesNPE() {
        Result<String, String> result = Result.error("Error");
        assertThatThrownBy(() -> result.map(null))
                .isInstanceOf(NullPointerException.class);
    }
}
