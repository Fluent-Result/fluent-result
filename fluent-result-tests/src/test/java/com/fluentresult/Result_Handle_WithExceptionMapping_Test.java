package com.fluentresult;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.*;

class Result_Handle_WithExceptionMapping_Test {

    @Test
    void handle_withExceptionMapping_success_shouldContainValue() {
        Result<String, Exception> result = Result.handle(
                () -> "Success",
                ex -> fail("Should not map exception"));
        assertThat(result).hasValue("Success");
    }

    @Test
    void handle_withExceptionMapping_success_shouldContainException() {
        Result<Integer, String> result = Result.handle(
                () -> {
                    throw new IOException("Error");
                },
                Exception::getMessage);
        assertThat(result).hasError("Error");
    }

    @Test
    void handle_withExceptionMapping_nullCallableGivesNPE() {
        assertThatThrownBy(() -> Result.handle(null, Exception::getMessage))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_withExceptionMapping_nullValueFromCallableGivesNPE() {
        assertThatThrownBy(() -> Result.handle(() -> null, Exception::getMessage))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_withExceptionMapping_nullExceptionMapperGivesNPE() {
        assertThatThrownBy(() -> Result.handle(() -> "Success", null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void handle_withExceptionMapping_nullValueFromExceptionMapperGivesNPE() {
        assertThatThrownBy(() -> Result.handle(
                () -> {
                    throw new IOException("Error");
                },
                ex -> null))
                .isInstanceOf(NullPointerException.class);
    }
}
