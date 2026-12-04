package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class BooleanResult_FlatMap_Test {

    @Test
    void flatMap_success_shouldFlatMapValue() {
        assertThat(BooleanResult.success(true)
                .flatMap(val -> Result.success(val ? "Success" : "Failure")))
                .hasValue("Success");
    }

    @Test
    void flatMap_error_shouldNotMapValue() {
        Result<Boolean, String> result = BooleanResult.error("Error")
                .flatMap(value -> Result.success(!value));
        assertThat(result).isNotNull();
    }
}