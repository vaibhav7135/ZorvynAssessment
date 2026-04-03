package com.zorvyn.assessment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.zorvyn.assessment.entity.Type;

import java.time.LocalDate;
import java.util.List;
import com.zorvyn.assessment.entity.FinancialRecord;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    List<FinancialRecord> findByType(Type type);

    @Query("SELECT SUM(f.amount) FROM FinancialRecord f WHERE f.type = :type")
    Double sumByType(Type type);
    
    List<FinancialRecord> findByCategory(String category);
    List<FinancialRecord> findByDateBetween(LocalDate start, LocalDate end);
    @Query("SELECT f.category, SUM(f.amount) FROM FinancialRecord f GROUP BY f.category")
    List<Object[]> getCategoryTotals();

    @Query("SELECT MONTH(f.date), SUM(f.amount) FROM FinancialRecord f GROUP BY MONTH(f.date)")
    List<Object[]> getMonthlyTrends();
}
