package org.example.bai3;

import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền rút không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public WithdrawRequestDto() {
    }

    public WithdrawRequestDto(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}