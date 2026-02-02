package com.jrd.service;


import com.jrd.entities.Expense;
import com.jrd.entities.Revenue;
import com.jrd.entities.Sales;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Service
public class JrdServiceImpl implements JrdService{

    @Override
    public Sales getSales() {
        log.info("inside Service : {} method : {}", "JrdServiceImpl", "getSales");
        List<Long> salesValues = new ArrayList<>();
        for (int i = 1; i <= generateRandomIntInRange(10L, 20L); i++) {
            Long randomValue = generateRandomIntInRange(4000L, 8000L);
            salesValues.add(randomValue);
        }
        Long total = salesValues.stream().mapToLong(Long::longValue).sum();
        Sales sale = new Sales();
        sale.setName("Sales");
        sale.setValues(salesValues);
        sale.setTotal(total);
        sale.setAvgPct((int) (salesValues.stream().mapToInt(Long::intValue).average().orElse(0.0))/100);
        return sale;
    }

    @Override
    public Expense getExpense() {
        log.info("inside Service : {} method : {}", "JrdServiceImpl", "getExpense");
        List<Long> expenseValues = new ArrayList<>();
        for (int i = 1; i <= generateRandomIntInRange(10L, 20L); i++) {
            Long randomValue = generateRandomIntInRange(1000L, 3000L);
            expenseValues.add(randomValue);
        }
        Long total = expenseValues.stream().mapToLong(Long::longValue).sum();
        Expense expense = new Expense();
        expense.setName("Expenses");
        expense.setValues(expenseValues);
        expense.setTotal(total);
        expense.setAvgPct((int) (expenseValues.stream().mapToInt(Long::intValue).average().orElse(0.0))/100);
        return expense;
    }

    @Override
    public Revenue getRevenue() {
        log.info("inside Service : {} method : {}", "JrdServiceImpl", "getRevenue");
        List<Long> revenueValues = new ArrayList<>();
        for (int i = 1; i <= generateRandomIntInRange(10L, 20L); i++) {
            Long randomValue = generateRandomIntInRange(5000L, 10000L);
            revenueValues.add(randomValue);
        }
        Long total = revenueValues.stream().mapToLong(Long::longValue).sum();
        Revenue revenue = new Revenue();
        revenue.setName("Revenue");
        revenue.setValues(revenueValues);
        revenue.setTotal(total);
        revenue.setAvgPct((int) (revenueValues.stream().mapToInt(Long::intValue).average().orElse(0.0))/100);
        return revenue;
    }

    public Long generateRandomInt() {
        // Generates a random integer within the entire Long range
        return ThreadLocalRandom.current().nextLong();
    }

    public Long generateRandomIntInRange(Long min, Long max) {
        // Generates a random integer between min (inclusive) and max (exclusive)
        // Note: nextInt(min, max + 1) makes the max value inclusive
        return ThreadLocalRandom.current().nextLong(min, max + 1);
    }

}
