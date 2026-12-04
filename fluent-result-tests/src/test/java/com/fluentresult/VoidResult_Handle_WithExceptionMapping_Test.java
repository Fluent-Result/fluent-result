package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class VoidResult_Handle_WithExceptionMapping_Test {

    @Test
    void handle_withExceptionMapping_success_shouldBeSuccess() {
        VoidResult<Exception> result = VoidResult.handle(
                () -> {},
                ex -> fail("Should not map exception"));
        assertThat(result).isSuccess();
    }

    @Test
    void handle_withExceptionMapping_success_shouldContainException() {
        VoidResult<String> result = VoidResult.handle(
                () -> {
                    throw new IOException("Error");
                },
                Exception::getMessage);
        assertThat(result).hasError("Error");
    }

    @Test
    void handle_withExceptionMapping_nullCallableGivesNPE() {
        assertThatThrownBy(() -> VoidResult.handle(null, Exception::getMessage))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_withExceptionMapping_nullExceptionMapperGivesNPE() {
        assertThatThrownBy(() -> VoidResult.handle(() -> {}, null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_withExceptionMapping_nullValueFromExceptionMapperGivesNPE() {
        assertThatThrownBy(() -> VoidResult.handle(
                () -> {
                    throw new IOException("Error");
                },
                ex -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
