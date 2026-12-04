package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class BooleanResult_SuccessFalse_Test {

    @Test
    void mapToResult_successFlase_shouldCreateWithFalseValue() {
        BooleanResult<String> result = BooleanResult.successFalse();
        assertThat(result).isFalse();
    }
}