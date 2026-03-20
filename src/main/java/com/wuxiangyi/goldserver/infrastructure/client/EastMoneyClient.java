package com.wuxiangyi.goldserver.infrastructure.client;

import com.wuxiangyi.goldserver.config.EastMoneyProperties;
import com.wuxiangyi.goldserver.exception.BusinessException;
import com.wuxiangyi.goldserver.infrastructure.client.dto.EastMoneyQuotePayload;
import com.wuxiangyi.goldserver.infrastructure.client.dto.EastMoneyQuoteResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class EastMoneyClient {

    private final RestClient eastMoneyRestClient;
    private final EastMoneyProperties properties;

    public EastMoneyClient(RestClient eastMoneyRestClient, EastMoneyProperties properties) {
        this.eastMoneyRestClient = eastMoneyRestClient;
        this.properties = properties;
    }

    public EastMoneyQuotePayload fetchQuote() {
        try {
            EastMoneyQuoteResponse response = eastMoneyRestClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path(properties.quotePath())
                            .queryParam("invt", "2")
                            .queryParam("fltt", "2")
                            .queryParam("ut", "fa5fd1943c7b386f172d6893dbfba10b")
                            .queryParam("secid", properties.secid())
                            .queryParam("fields", properties.fields())
                            .build())
                    .retrieve()
                    .body(EastMoneyQuoteResponse.class);

            if (response == null || response.data() == null) {
                throw new BusinessException("Failed to fetch data from EastMoney");
            }

            return response.data();
        } catch (RestClientException ex) {
            throw new BusinessException("EastMoney request failed", ex);
        }
    }
}
