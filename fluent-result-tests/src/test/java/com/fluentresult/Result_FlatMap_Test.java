package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_FlatMap_Test {

    @Test
    void flatMap_success_shouldFlatMapValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.flatMap(val -> Result.success(val.length())))
                .hasValue(7);
    }

    @Test
    void flatMap_error_shouldNotFlatMap() {
        Result<String, String> result = Result.error("Error");
        Result<String, String> flatMapped = result.flatMap(
                val -> fail("Should not be run"));
        assertThat(flatMapped).hasError("Error");
    }

    @Test
    void flatMap_success_nullValueFromFunctionGivesNPE() {
        Result<String, String> result = Result.success("Success");
        assertThatThrownBy(() -> result.flatMap(val -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void flatMap_error_nullFunctionGivesNPE() {
        Result<String, String> result = Result.error("Error");
        assertThatThrownBy(() -> result.flatMap(null))
                .isInstanceOf(NullPointerException.class);
    }
}
