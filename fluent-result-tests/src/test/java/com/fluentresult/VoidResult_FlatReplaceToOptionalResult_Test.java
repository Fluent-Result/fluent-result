package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class VoidResult_FlatReplaceToOptionalResult_Test {

    @Test
    void flatReplaceToOptionalResult_success_flatReplaceWithSuccess() {
        OptionalResult<String, String> result =
                VoidResult.<String>success()
                        .flatReplaceToOptionalResult(() -> OptionalResult.success("Success"));
        assertThat(result).hasValue("Success");
    }

    @Test
    void flatReplaceToOptionalResult_error_shouldKeepOriginalError() {
        OptionalResult<String, String> result =
                VoidResult.error("Error")
                        .flatReplaceToOptionalResult(() -> OptionalResult.success("Success"));
        assertThat(result).hasError("Error");
    }
}
