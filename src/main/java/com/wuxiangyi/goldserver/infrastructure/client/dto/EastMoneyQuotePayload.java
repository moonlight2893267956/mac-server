package com.wuxiangyi.goldserver.infrastructure.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record EastMoneyQuotePayload(
        @JsonProperty("f43") Long latestPrice,
        @JsonProperty("f44") Long highestPrice,
        @JsonProperty("f45") Long lowestPrice,
        @JsonProperty("f46") Long openPrice,
        @JsonProperty("f47") Long volume,
        @JsonProperty("f170") Long changePercent
) {
}
