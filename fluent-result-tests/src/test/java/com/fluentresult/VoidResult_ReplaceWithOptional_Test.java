package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class VoidResult_ReplaceWithOptional_Test {

    @Test
    void replaceWithOptional_success_successfullyMapValue() {
        OptionalResult<String, String> result =
                VoidResult.<String>success()
                        .replaceWithOptional(() -> Optional.of("Success"));
        assertThat(result).hasValue("Success");
    }

    @Test
    void replaceWithOptional_error_notNull() {
        VoidResult<String> result = VoidResult.error("Error");
        OptionalResult<String, String> replaced = result.replaceWithOptional(() -> Optional.of("Replaced"));
        assertThat(replaced).isNotNull();
    }
}
