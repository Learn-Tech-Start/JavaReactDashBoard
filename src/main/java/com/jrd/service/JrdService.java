package com.jrd.service;

import com.jrd.entities.Expense;
import com.jrd.entities.Revenue;
import com.jrd.entities.Sales;

public interface JrdService {


    Sales getSales();

    Revenue getRevenue();

    Expense getExpense();

}