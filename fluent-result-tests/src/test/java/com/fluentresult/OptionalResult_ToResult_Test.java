package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_ToResult_Test {

    @Test
    void toResult_success_shouldCreateResultContaining() {
        Result<String, String> result = OptionalResult.<String, String>success("Success")
                .toResult(() -> "Error");
        assertThat(result).hasValue("Success");
    }

    @Test
    void toResult_empty_shouldRunErrorSupplier() {
        Result<String, String> result = OptionalResult.<String, String>empty()
                .toResult(() -> "Error");
        assertThat(result).hasError("Error");
    }

    @Test
    void toResult_error_shouldKeepError() {
        Result<String, String> result = OptionalResult.<String, String>error("OriginalError")
                .toResult(() -> "Error");
        assertThat(result).hasError("OriginalError");
    }
}
