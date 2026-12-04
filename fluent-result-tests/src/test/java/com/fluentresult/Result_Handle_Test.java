package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_Handle_Test {

    @Test
    void handle_success_shouldContainValue() {
        Result<String, Exception> result = Result.handle(() -> "Success");
        assertThat(result).hasValue("Success");
    }

    @Test
    void handle_success_shouldContainException() {
        Result<String, Exception> result = Result.handle(() -> {
            throw new IOException("Error");
        });
        assertThat(result).error().isInstanceOf(IOException.class);
    }

    @Test
    void handle_nullCallableGivesNPE() {
        assertThatThrownBy(() -> Result.handle(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_nullValueFromCallableGivesNPE() {
        assertThatThrownBy(() -> Result.handle(() -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_interruptedException_shouldContainExceptionAndRestoreInterruptStatus() {
        Result<String, Exception> result = Result.handle(() -> {
            throw new InterruptedException("Interrupted");
        });
        boolean interrupted = Thread.interrupted(); // reads and clears the flag
        assertThat(interrupted).isTrue();
        assertThat(result).error().isInstanceOf(InterruptedException.class);
    }

    @Test
    void handle_otherException_shouldNotInterruptThread() {
        Result.handle(() -> {
            throw new IOException("Error");
        });
        assertThat(Thread.currentThread().isInterrupted()).isFalse();
    }
}
