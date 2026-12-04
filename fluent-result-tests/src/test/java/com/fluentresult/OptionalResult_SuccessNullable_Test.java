package com.fluentresult;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class OptionalResult_SuccessNullable_Test {

    @Test
    void verifyValue_successNullable_shouldContainValue() {
        OptionalResult<String, String> result =
                OptionalResult.successNullable("Success");
        assertThat(result).hasValue("Success");
    }

    @Test
    void verifyValue_successNullable_shouldBeEmpty() {
        OptionalResult<String, String> result =
                OptionalResult.successNullable(null);
        assertThat(result).isEmpty();
    }
}
