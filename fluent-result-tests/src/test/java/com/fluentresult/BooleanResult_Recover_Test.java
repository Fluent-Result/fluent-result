package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class BooleanResult_Recover_Test {

    @Test
    void recover_success_shouldRemainFalse() {
        assertThat(BooleanResult.success(false)
                .recover(e -> true))
                .isFalse();
    }

    @Test
    void recover_empty_shouldRemainTrue() {
        assertThat(BooleanResult.success(true)
                .recover(e -> false))
                .isTrue();
    }

    @Test
    void recover_error_shouldApplyRecoverFunction() {
        assertThat(BooleanResult.error("Error")
                .recover(e -> true))
                .isTrue();
    }
}
