package com.wuxiangyi.goldserver.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "eastmoney")
public record EastMoneyProperties(
        @NotBlank String baseUrl,
        @NotBlank String quotePath,
        @NotBlank String secid,
        @NotBlank String fields
) {
}
