package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class Result_FlatMapToBooleanResult_Test {

    @Test
    void flatMapToBooleanResult_success_shouldFlatMapValue() {
        Result<String, String> result = Result.success("Success");
        assertThat(result.flatMapToBooleanResult(val -> BooleanResult.success(true)))
                .isTrue();
    }

    @Test
    void flatMapToBooleanResult_error_notNull() {
        BooleanResult<String> result = Result.error("Error")
                .flatMapToBooleanResult(o -> BooleanResult.error("Success"));
        assertThat(result).isNotNull();
    }
}