package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class Result_FlatRecover_Test {

    @Test
    void flatRecover_success_shouldReturnValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.flatRecover(error -> Result.success("replaced error " + error)))
                .hasValue("Success");
    }

    @Test
    void flatRecover() {
        Result<String, String> result = Result.error("Error");
        assertThat(result.flatRecover(error -> Result.success("replaced error " + error)))
                .hasValue("replaced error Error");
    }

    @Test
    void flatRecover_change_error_type() {
        Result<String, String> result = Result.error("Error");
        Result<String, Integer> result2 = result.flatRecover(error -> Result.error(error.length()));
        assertThat(result2).isError();
    }
}
