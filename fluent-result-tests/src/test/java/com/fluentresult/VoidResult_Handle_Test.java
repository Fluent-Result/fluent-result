package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class VoidResult_Handle_Test {

    @Test
    void handle_success_shouldBeSuccess() {
        VoidResult<Exception> result = VoidResult.handle(() -> {});
        assertThat(result).isSuccess();
    }

    @Test
    void handle_success_shouldContainException() {
        VoidResult<Exception> result = VoidResult.handle(() -> {
            throw new IOException("Error");
        });
        assertThat(result).error().isInstanceOf(IOException.class);
    }

    @Test
    void handle_nullCallableGivesNPE() {
        assertThatThrownBy(() -> VoidResult.handle(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_interruptedException_shouldContainExceptionAndRestoreInterruptStatus() {
        VoidResult<Exception> result = VoidResult.handle(() -> {
            throw new InterruptedException("Interrupted");
        });
        boolean interrupted = Thread.interrupted(); // reads and clears the flag
        assertThat(interrupted).isTrue();
        assertThat(result).error().isInstanceOf(InterruptedException.class);
    }

    @Test
    void handle_otherException_shouldNotInterruptThread() {
        VoidResult.handle(() -> {
            throw new IOException("Error");
        });
        assertThat(Thread.currentThread().isInterrupted()).isFalse();
    }
}
