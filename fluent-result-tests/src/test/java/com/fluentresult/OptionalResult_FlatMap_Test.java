package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_FlatMap_Test {

    @Test
    void flatMap_success_shouldFlatMapValue() {
        OptionalResult<String, String> result = OptionalResult.success("Success");
        assertThat(result.flatMap(
                maybeVal -> Result.success(maybeVal.map(String::length).orElse(3))))
                .hasValue(7);
    }

    @Test
    void flatMap_empty_notNull() {
        OptionalResult<Integer, String> result = OptionalResult.empty();
        Result<Integer, String> flatmapped = result.flatMap(integer -> Result.success(integer.orElse(123)));
        assertThat(flatmapped).isNotNull();
    }

    @Test
    void flatMap_error_notNull() {
        OptionalResult<Integer, String> result = OptionalResult.error("Error");
        Result<Integer, String> flatmapped = result.flatMap(integer -> Result.success(integer.orElse(123)));
        assertThat(flatmapped).isNotNull();
    }
}