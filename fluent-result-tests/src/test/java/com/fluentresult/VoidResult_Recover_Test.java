package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class VoidResult_Recover_Test {

    @Test
    void flatRecover_success_shouldRemainSuccess() {
        assertThat(VoidResult.success()
                .recover())
                .isSuccess();
    }

    @Test
    void flatRecover_error_shouldBeSuccess() {
        assertThat(VoidResult.error("Error")
                .recover())
                .isSuccess();
    }
}
