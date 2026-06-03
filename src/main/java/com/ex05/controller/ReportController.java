package com.ex05.controller;

import com.ex05.dto.RevenueResponse;
import com.ex05.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/revenue")
    public ResponseEntity<RevenueResponse> getRevenue(
            @RequestParam(defaultValue = "month") String type
    ) {
        return ResponseEntity.ok(reportService.getRevenue(type));
    }
}