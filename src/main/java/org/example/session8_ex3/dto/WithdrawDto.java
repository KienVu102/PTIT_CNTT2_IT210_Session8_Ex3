package org.example.session8_ex3.dto;

import jakarta.validation.constraints.NotNull;
import org.example.session8_ex3.validation.MultipleOfTenThousand;

public class WithdrawDto {

    @NotNull(message = "Số tiền rút không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public WithdrawDto() {}
    public Long getWithdrawAmount() { return withdrawAmount; }
    public void setWithdrawAmount(Long withdrawAmount) { this.withdrawAmount = withdrawAmount; }
}