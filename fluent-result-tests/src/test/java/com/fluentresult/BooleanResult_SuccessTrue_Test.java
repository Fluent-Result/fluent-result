package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class BooleanResult_SuccessTrue_Test {

    @Test
    void mapToResult_successTrue_shouldCreateWithTrueValue() {
        BooleanResult<String> result = BooleanResult.successTrue();
        assertThat(result).isTrue();
    }
}
