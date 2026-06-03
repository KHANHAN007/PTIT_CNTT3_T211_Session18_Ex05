package com.ex05.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class RevenueResponse {
    private String type;
    private BigDecimal totalRevenue;
}