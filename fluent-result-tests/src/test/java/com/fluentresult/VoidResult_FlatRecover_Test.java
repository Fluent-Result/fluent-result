package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;

class VoidResult_FlatRecover_Test {

    @Test
    void flatFlatRecover_success_shouldReturnValue() {
        VoidResult<String> result = VoidResult.success();
        VoidResult<String> shouldNotBeError = result
                .flatRecover(error -> VoidResult.error("Error"));
        assertThat(shouldNotBeError).isSuccess();
    }

    @Test
    void flatFlatRecover_error_shouldApplyRecoverFunction() {
        assertThat(VoidResult.error("Error")
                .flatRecover(error -> VoidResult.success()))
                .isSuccess();
    }
    @Test
    void flatFlatRecover_error_change_error_type() {
        VoidResult<String> result1 = VoidResult.error("Error");
        VoidResult<Integer> result2 = result1
                .flatRecover(error -> VoidResult.error(error.length()));
        assertThat(result2).isError();
    }
}
