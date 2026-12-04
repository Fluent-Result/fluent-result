package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class VoidResult_FlatReplaceToBooleanResult_Test {

    @Test
    void flatReplaceToOptionalResult_success_flatReplaceWithSuccess() {
        BooleanResult<String> result =
                VoidResult.<String>success()
                        .flatReplaceToBooleanResult(() -> BooleanResult.success(false));
        assertThat(result).isFalse();
    }

    @Test
    void flatReplaceToBooleanResult_success_flatReplaceWithError() {
        BooleanResult<String> result =
                VoidResult.<String>success()
                        .flatReplaceToBooleanResult(() -> BooleanResult.error("Error"));
        assertThat(result).hasError("Error");
    }

    @Test
    void flatReplaceToBooleanResult_Error_notNull() {
        BooleanResult<String> result = VoidResult.error("Error")
                .flatReplaceToBooleanResult(() -> BooleanResult.success(true));
        assertThat(result).isNotNull();

    }
}
