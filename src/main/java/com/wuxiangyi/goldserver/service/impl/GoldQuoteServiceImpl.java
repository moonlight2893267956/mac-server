package com.wuxiangyi.goldserver.service.impl;

import com.wuxiangyi.goldserver.exception.BusinessException;
import com.wuxiangyi.goldserver.infrastructure.client.EastMoneyClient;
import com.wuxiangyi.goldserver.infrastructure.client.dto.EastMoneyQuotePayload;
import com.wuxiangyi.goldserver.service.GoldQuoteService;
import com.wuxiangyi.goldserver.service.dto.GoldQuoteResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

@Service
public class GoldQuoteServiceImpl implements GoldQuoteService {

    private static final String SYMBOL = "AU9999";

    private final EastMoneyClient eastMoneyClient;

    public GoldQuoteServiceImpl(EastMoneyClient eastMoneyClient) {
        this.eastMoneyClient = eastMoneyClient;
    }

    @Override
    public GoldQuoteResponse getCurrentQuote() {
        EastMoneyQuotePayload payload = eastMoneyClient.fetchQuote();

        validate(payload);

        return new GoldQuoteResponse(
                SYMBOL,
                normalizePrice(payload.latestPrice()),
                normalizePercent(payload.changePercent()),
                normalizePrice(payload.openPrice()),
                normalizePrice(payload.highestPrice()),
                normalizePrice(payload.lowestPrice()),
                payload.volume(),
                Instant.now()
        );
    }

    private void validate(EastMoneyQuotePayload payload) {
        if (payload.latestPrice() == null
                || payload.highestPrice() == null
                || payload.lowestPrice() == null
                || payload.openPrice() == null
                || payload.volume() == null
                || payload.changePercent() == null) {
            throw new BusinessException("EastMoney returned incomplete quote data");
        }
    }

    private BigDecimal normalizePrice(Long rawValue) {
        if (Math.abs(rawValue) >= 10_000) {
            return divideByHundred(rawValue);
        }

        return BigDecimal.valueOf(rawValue).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal normalizePercent(Long rawValue) {
        if (Math.abs(rawValue) > 100) {
            return divideByHundred(rawValue);
        }

        return BigDecimal.valueOf(rawValue).setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal divideByHundred(Long rawValue) {
        return BigDecimal.valueOf(rawValue)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
}
