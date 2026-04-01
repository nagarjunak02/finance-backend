package com.finance.finance_backend.service;

import com.finance.finance_backend.model.FinancialRecord;
import com.finance.finance_backend.model.User;
import com.finance.finance_backend.repository.FinancialRecordRepository;
import com.finance.finance_backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public FinancialRecordService(FinancialRecordRepository recordRepository,
                                  UserRepository userRepository) {
        this.recordRepository = recordRepository;
        this.userRepository = userRepository;
    }



    public FinancialRecord createRecord(FinancialRecord record) {

        if (record.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User ID required");
        }

        User user = userRepository.findById(record.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        // ROLE CHECK
        if (user.getRole() == null || user.getRole().name().equals("VIEWER")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }


        return recordRepository.save(record);

        }
    public List<FinancialRecord> getAllRecords() {
        return recordRepository.findAll();
    }
    public Map<String, Double> getSummary() {

        List<FinancialRecord> records = recordRepository.findAll();

        double totalIncome = 0;
        double totalExpense = 0;

        for (FinancialRecord record : records) {
            if (record.getType().equalsIgnoreCase("income")) {
                totalIncome += record.getAmount();
            } else if (record.getType().equalsIgnoreCase("expense")) {
                totalExpense += record.getAmount();
            }
        }

        double balance = totalIncome - totalExpense;

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpense", totalExpense);
        summary.put("balance", balance);

        return summary;
    }
}