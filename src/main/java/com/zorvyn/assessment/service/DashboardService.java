package com.zorvyn.assessment.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zorvyn.assessment.entity.Type;
import com.zorvyn.assessment.repository.FinancialRecordRepository;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepository repo;

    // 💰 Summary
    public Map<String, Double> getSummary() {
        Double income = repo.sumByType(Type.INCOME);
        Double expense = repo.sumByType(Type.EXPENSE);

        Map<String, Double> map = new HashMap<>();
        map.put("income", income != null ? income : 0);
        map.put("expense", expense != null ? expense : 0);
        map.put("balance", (income != null ? income : 0) - (expense != null ? expense : 0));

        return map;
    }

    // 📊 Category-wise totals
    public List<Object[]> categoryTotals() {
        return repo.getCategoryTotals();
    }

    // 📅 Monthly trends
    public List<Object[]> monthlyTrends() {
        return repo.getMonthlyTrends();
    }
}
