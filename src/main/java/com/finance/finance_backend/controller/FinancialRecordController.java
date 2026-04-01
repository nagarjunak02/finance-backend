package com.finance.finance_backend.controller;

import com.finance.finance_backend.model.FinancialRecord;
import com.finance.finance_backend.service.FinancialRecordService;
import org.springframework.web.bind.annotation.*;
import com.finance.finance_backend.response.ApiResponse;

import java.util.*;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    private final FinancialRecordService recordService;

    public FinancialRecordController(FinancialRecordService recordService) {
        this.recordService = recordService;
    }


    // Create record
    @PostMapping
    public ApiResponse<FinancialRecord> createRecord(@RequestBody FinancialRecord record) {
        FinancialRecord saved = recordService.createRecord(record);
        return new ApiResponse<>("success", saved);
    }

    // Get all records
    @GetMapping
    public ApiResponse<List<FinancialRecord>> getAllRecords() {
        List<FinancialRecord> records = recordService.getAllRecords();
        return new ApiResponse<>("success", records);
    }
    @GetMapping("/summary")
    public ApiResponse<Map<String, Double>> getSummary() {
        Map<String, Double> summary = recordService.getSummary();
        return new ApiResponse<>("success", summary);
    }
}