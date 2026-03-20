package com.wuxiangyi.goldserver.infrastructure.client.dto;

public record EastMoneyQuoteResponse(
        Integer rc,
        String rt,
        EastMoneyQuotePayload data
) {
}
