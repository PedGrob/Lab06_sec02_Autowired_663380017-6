package com.example.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.model.Customer;

@Service
public class CustomerService {
	public Long getCustomerById;
	public Customer getCustomerById(Long id) {
		return new Customer(id,"Alice");
	}
	public Customer getCustomerByIdName(Long id, String name) {
		return new Customer(id,name);
	}
	public List<Customer> getCustomerList(){
		List<Customer> customers = new ArrayList<>();
		customers.add(getCustomerByIdName(Long.valueOf(1),"John"));
		customers.add(getCustomerByIdName(Long.valueOf(2),"Nohn"));
		customers.add(getCustomerByIdName(Long.valueOf(3),"Bohn"));
		customers.add(getCustomerByIdName(Long.valueOf(4),"Kohn"));
		customers.add(getCustomerByIdName(Long.valueOf(5),"Tohn"));
		return customers;
	}
}
