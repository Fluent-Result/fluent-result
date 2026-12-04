package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_FlatMapToOptionalResult_Test {

    @Test
    void flatMapToOptionalResult_success_shouldFlatMapValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.flatMapToOptionalResult(val -> OptionalResult.success(val.length())))
                .hasValue(7);
    }

    @Test
    void flatMapToOptionalResult_error_notNull() {
        OptionalResult<String, String> result = Result.error("Error")
                .flatMapToOptionalResult(o -> OptionalResult.success("Success"));
        assertThat(result).isNotNull();
    }
}