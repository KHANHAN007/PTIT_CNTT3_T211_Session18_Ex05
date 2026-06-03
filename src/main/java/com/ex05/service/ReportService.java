package com.ex05.service;

import com.ex05.dto.RevenueResponse;
import com.ex05.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.*;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;

    public RevenueResponse getRevenue(String type) {
        LocalDateTime startDate;
        LocalDateTime endDate = LocalDateTime.now();

        if (type == null || type.isBlank()) {
            type = "month";
        }

        switch (type) {
            case "day" -> startDate = LocalDate.now().atStartOfDay();

            case "month" -> startDate = LocalDate.now()
                    .withDayOfMonth(1)
                    .atStartOfDay();

            case "year" -> startDate = LocalDate.now()
                    .withDayOfYear(1)
                    .atStartOfDay();

            default -> throw new RuntimeException("type chỉ được là day, month hoặc year");
        }

        BigDecimal totalRevenue = orderRepository.calculateRevenue(startDate, endDate);

        return new RevenueResponse(type, totalRevenue);
    }
}