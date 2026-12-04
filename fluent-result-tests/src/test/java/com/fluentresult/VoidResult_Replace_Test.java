package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class VoidResult_Replace_Test {

    @Test
    void replace_success_successfullyMapValue() {
        Result<String, String> result =
                VoidResult.<String>success()
                        .replace(() -> "Success");
        assertThat(result).hasValue("Success");
    }

    @Test
    void replace_error_notNull() {
        VoidResult<String> result = VoidResult.error("Error");
        Result<String, String> replaced = result.replace(() -> "Replaced");
        assertThat(replaced).isNotNull();
    }
}
