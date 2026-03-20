package com.wuxiangyi.goldserver.service.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record GoldQuoteResponse(
        String symbol,
        BigDecimal price,
        BigDecimal changePercent,
        BigDecimal openPrice,
        BigDecimal highPrice,
        BigDecimal lowPrice,
        Long volume,
        Instant fetchedAt
) {
}
