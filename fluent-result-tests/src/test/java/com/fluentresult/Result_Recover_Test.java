package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class Result_Recover_Test {

    @Test
    void recover_success_shouldRemainExistingSuccess() {
        assertThat(Result.success("Success")
                .recover(e -> "Recovered"))
                .hasValue("Success");
    }

    @Test
    void recover_error_shouldApplyRecoverFunction() {
        assertThat(Result.error("Error")
                .recover(e -> "Recovered"))
                .hasValue("Recovered");
    }
}
