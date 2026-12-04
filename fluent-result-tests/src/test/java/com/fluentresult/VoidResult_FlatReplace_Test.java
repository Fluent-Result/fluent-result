package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class VoidResult_FlatReplace_Test {

    @Test
    void flatReplace_success_flatReplaceWithSuccessResult() {
        Result<String, String> result =
                VoidResult.<String>success()
                        .flatReplace(() -> Result.success("Success"));
        assertThat(result).hasValue("Success");
    }

    @Test
    void flatReplace_error_shouldKeepOriginalError() {
        Result<String, String> result =
                VoidResult.error("Error")
                        .flatReplace(() -> Result.success("Success"));
        assertThat(result).hasError("Error");
    }
}
