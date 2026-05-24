package com.codegym.customerslist.service;

import com.codegym.customerslist.model.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> findAll();

    Customer findById(int id);
}
