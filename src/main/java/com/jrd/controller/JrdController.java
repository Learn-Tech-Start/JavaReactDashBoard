package com.jrd.controller;

import com.jrd.entities.Expense;
import com.jrd.entities.Revenue;
import com.jrd.entities.Sales;
import com.jrd.service.JrdService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@Slf4j
@RestController
@RequestMapping("/jrd")
@AllArgsConstructor
public class JrdController {

    private final JrdService service;

    /*
    @GetMapping(value = "/{id}", produces = "application/json")
    @PostMapping(consumes = "application/json", produces = "application/json")
    */

    @GetMapping(value = "/jrdTestApi", produces = "application/json")
    public String testApi(){
        return "JrdController is working.";
    }

    @GetMapping(value = "/getSales", produces = "application/json")
    public Sales getSales() throws IOException {
        log.info("inside RestController : {} Api : {}", this.getClass().getName(), "/getSales");
        return service.getSales();
    }

    @GetMapping(value = "/getRevenue", produces = "application/json")
    public Revenue getRevenue() throws IOException {
        log.info("inside RestController : {} Api : {}", this.getClass().getName(), "/getRevenue");
        return service.getRevenue();
    }

    @GetMapping(value = "/getExpense", produces = "application/json")
    public Expense getExpense() throws IOException {
        log.info("inside RestController : {} Api : {}", this.getClass().getName(), "/getExpense");
        return service.getExpense();
    }

}
