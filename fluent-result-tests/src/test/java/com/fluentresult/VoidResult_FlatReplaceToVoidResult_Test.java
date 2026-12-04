package com.fluentresult;

import org.junit.jupiter.api.Test;

import static com.fluentresult.assertj.FluentResultAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

class VoidResult_FlatReplaceToVoidResult_Test {

    @Test
    void flatReplaceToVoidResult_success_flatReplaceWithSuccessVoidResult() {
        VoidResult<String> result =
                VoidResult.<String>success()
                        .flatReplaceToVoidResult(VoidResult::success);
        assertThat(result).isSuccess();
    }

    @Test
    void flatReplaceToVoidResult_success_flatReplaceWithErrorVoidResult() {
        VoidResult<String> result =
                VoidResult.<String>success()
                        .flatReplaceToVoidResult(() -> VoidResult.error("Error"));
        assertThat(result).hasError("Error");
    }


    @Test
    void flatReplaceToViodResult_Error_notNull() {
        VoidResult<String> result = VoidResult.error("Error")
                .flatReplaceToVoidResult(() -> VoidResult.success());
        assertThat(result).isNotNull();

    }
}
