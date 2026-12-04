package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class Result_MapToBoolean_Test {

    @Test
    void mapToBoolean_success_shouldMapToBoolean() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.mapToBoolean(val -> true)).isTrue();
    }

    @Test
    void mapToBoolean_error_notNull() {
        BooleanResult<String> result = Result.error("Error")
                .mapToBoolean(val -> true);
        assertThat(result).isNotNull();

    }
}