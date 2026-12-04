package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_MapValue_Test {

    @Test
    void mapValue_success_successfullyMapValue() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>success("Success")
                        .mapValue(String::length);
        assertThat(result).hasValue(7);
    }

    @Test
    void mapValue_success_mapToNullGivesEmpty() {
        OptionalResult<String, String> result =
                OptionalResult.<String, String>success("Success")
                        .mapValue(val -> null);
        assertThat(result).isEmpty();
    }

    @Test
    void mapValue_empty_shouldRemainEmpty() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>empty()
                        .mapValue(String::length);
        assertThat(result).isEmpty();
    }

    @Test
    void mapValue_error_shouldKeepOriginalError() {
        OptionalResult<Integer, String> result =
                OptionalResult.<String, String>error("OriginalError")
                        .mapValue(String::length);
        assertThat(result).hasError("OriginalError");
    }

    @Test
    void mapValue_empty_shouldNotRunFunctionWhenEmpty() {
        OptionalResult.empty().mapValue(
                val -> {
                    throw new RuntimeException();
                });
    }

    @Test
    void mapValue_error_shouldNotRunFunctionWhenError() {
        OptionalResult.error("OriginalError").mapValue(
                val -> {
                    throw new RuntimeException();
                });
    }

    @Test
    void mapValue_success_nullFunctionGivesNPE() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThatThrownBy(() -> result.mapValue(null))
                .isInstanceOf(NullPointerException.class);
    }
}
