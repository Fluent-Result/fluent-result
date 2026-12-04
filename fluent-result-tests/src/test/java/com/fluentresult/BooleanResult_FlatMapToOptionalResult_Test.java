package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class BooleanResult_FlatMapToOptionalResult_Test {

    @Test
    void flatMapToOptionalResult_success_shouldFlatMapValue() {
        assertThat(BooleanResult.success(true)
                .flatMapToOptionalResult(val -> OptionalResult.success(val ? "Success" : "Failure")))
                .hasValue("Success");
    }

    @Test
    void flatMap_error_shouldNotMapValue() {
        OptionalResult<Boolean, String> result = BooleanResult.error("Error")
                .flatMapToOptionalResult(value -> OptionalResult.success(!value));
        assertThat(result).isNotNull();
    }
}