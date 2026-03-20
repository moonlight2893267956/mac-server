package com.wuxiangyi.goldserver.controller;

import com.wuxiangyi.goldserver.common.model.ApiResponse;
import com.wuxiangyi.goldserver.service.GoldQuoteService;
import com.wuxiangyi.goldserver.service.dto.GoldQuoteResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/gold")
public class GoldQuoteController {

    private final GoldQuoteService goldQuoteService;

    public GoldQuoteController(GoldQuoteService goldQuoteService) {
        this.goldQuoteService = goldQuoteService;
    }

    @GetMapping("/quote")
    public ApiResponse<GoldQuoteResponse> getQuote() {
        return ApiResponse.success(goldQuoteService.getCurrentQuote());
    }
}
