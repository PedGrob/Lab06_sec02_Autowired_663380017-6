package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Customer;

@RestController
@RequestMapping("/setter")
public class SetterInjectionController {
	private CustomerService customerService;
	
	@Autowired
	public void setterInjectionCustomerService(CustomerService customerService) {
		this.customerService=customerService;
	}
	
	@GetMapping("/{id}")
	public String getCustomerById(@PathVariable Long id) {
		Customer cust = customerService.getCustomerById(id);
		return "Setter Injection Customer ID:"+cust.getId()+ ", Name:"+cust.getName();
	}
	
	@GetMapping("/customer/{id}/{name}")//http://localhost:8080/setter/customer/15/Alice
	public String getCustomerByIdName(@PathVariable Long id,@PathVariable String name) {
		Customer cust = customerService.getCustomerByIdName(id,name);
		return "Setter Injection Customer ID:"+cust.getId()+ ", Name:"+cust.getName();
	}
}
