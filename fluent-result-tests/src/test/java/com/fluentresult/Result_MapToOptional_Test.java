package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_MapToOptional_Test {

    @Test
    void mapToOptional_success_shouldMapToValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.mapToOptional(Optional::of)).hasValue("Success");
    }

    @Test
    void mapToOptional_success_shouldMapToEmpty() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.mapToOptional(val -> Optional.empty())).isEmpty();
    }

    @Test
    void mapToOptional_error_shouldKeepError() {
        Result<String, String> result = Result.error("Error");
        assertThat(result.mapToOptional(Optional::of)).hasError("Error");
    }

}
