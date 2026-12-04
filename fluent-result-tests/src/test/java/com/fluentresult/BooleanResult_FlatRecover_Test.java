package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class BooleanResult_FlatRecover_Test {

    @Test
    void flatRecover_success_shouldRemainExistingSuccess() {
        BooleanResult<String> result = BooleanResult.success(false);
        BooleanResult<String> shouldNotBeError = result.flatRecover(error -> BooleanResult.<String>success(true));
        assertThat(shouldNotBeError).isFalse();
    }

    @Test
    void flatRecover_error_shouldApplyRecoverFunction() {
        BooleanResult<String> result = BooleanResult.error("Error");
        assertThat(result.flatRecover(error -> BooleanResult.success(true)))
                .isTrue();
    }

    @Test
    void flatRecover_error_shouldApplyRecoverFunction_change_Error_type() {
        BooleanResult<String> result = BooleanResult.error("Error");
        BooleanResult<Boolean> result2 = result.flatRecover(error -> BooleanResult.error(true));
        assertThat(result2).hasError(true);
    }
}
