package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class VoidResult_ReplaceWithBoolean_Test {

    @Test
    void replaceWithBoolean_success_successfullyMapValue() {
        BooleanResult<String> result =
                VoidResult.<String>success()
                        .replaceWithBoolean(() -> true);
        assertThat(result).isTrue();
    }

    @Test
    void replaceWithBoolean_error_notNull() {
        VoidResult<String> result = VoidResult.error("Error");
        BooleanResult<String> replaced = result.replaceWithBoolean(() -> true);
        assertThat(replaced).isNotNull();
    }
}
