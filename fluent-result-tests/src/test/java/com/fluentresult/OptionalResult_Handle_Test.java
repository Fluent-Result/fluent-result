package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_Handle_Test {

    @Test
    void handle_success_shouldContainValue() {
        OptionalResult<String, Exception> result =
                OptionalResult.handle(() -> Optional.of("Success"));
        assertThat(result).hasValue("Success");
    }

    @Test
    void handle_success_shouldContainException() {
        OptionalResult<String, Exception> result = OptionalResult.handle(() -> {
            throw new IOException("Error");
        });
        assertThat(result).error().isInstanceOf(IOException.class);
    }

    @Test
    void handle_nullCallableGivesNPE() {
        assertThatThrownBy(() -> OptionalResult.handle(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_nullValueFromCallableGivesNPE() {
        assertThatThrownBy(() -> OptionalResult.handle(() -> null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_interruptedException_shouldContainExceptionAndRestoreInterruptStatus() {
        OptionalResult<String, Exception> result = OptionalResult.handle(() -> {
            throw new InterruptedException("Interrupted");
        });
        boolean interrupted = Thread.interrupted(); // reads and clears the flag
        assertThat(interrupted).isTrue();
        assertThat(result).error().isInstanceOf(InterruptedException.class);
    }

    @Test
    void handle_otherException_shouldNotInterruptThread() {
        OptionalResult.handle(() -> {
            throw new IOException("Error");
        });
        assertThat(Thread.currentThread().isInterrupted()).isFalse();
    }
}
