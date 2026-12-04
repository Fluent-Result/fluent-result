package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_Recover_Test {

    @Test
    void recover_success_shouldRemainExistingSuccess() {
        assertThat(OptionalResult.success("Success")
                .recover(e -> Optional.of("Recovered")))
                .hasValue("Success");
    }

    @Test
    void recover_empty_shouldRemainEmpty() {
        assertThat(OptionalResult.empty()
                .recover(e -> Optional.of("Recovered")))
                .isEmpty();
    }

    @Test
    void recover_error_shouldApplyRecoverFunctionAndBeSuccessValue() {
        assertThat(OptionalResult.error("Error")
                .recover(e -> Optional.of("Recovered")))
                .hasValue("Recovered");
    }

    @Test
    void recover_error_shouldApplyRecoverFunctionAndBeEmpty() {
        assertThat(OptionalResult.error("Error")
                .recover(e -> Optional.empty()))
                .isEmpty();
    }
}
