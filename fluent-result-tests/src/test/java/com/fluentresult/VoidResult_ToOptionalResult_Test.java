package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class VoidResult_ToOptionalResult_Test {

    @Test
    void toOptionalResult_success_shouldCreateEmptyOptionalResult() {
        VoidResult<String> voidResult = VoidResult.success();
        OptionalResult<String, String> result = voidResult.toOptionalResult();
        assertThat(result).isEmpty();
    }

    @Test
    void toOptionalResult_error_shouldKeepError() {
        VoidResult<String> voidResult = VoidResult.error("Error");
        OptionalResult<String, String> result = voidResult.toOptionalResult();
        assertThat(result).hasError("Error");
    }
}
