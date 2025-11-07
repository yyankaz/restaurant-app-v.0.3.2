package com.yyankaz.restaurant_app_v032.mapper;

import com.yyankaz.restaurant_app_v032.dto.CustomerDto;
import com.yyankaz.restaurant_app_v032.model.userflow.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public CustomerDto toDto(Customer customer){
        if(customer == null){
            return null;
        }

        CustomerDto dto = new CustomerDto();
        dto.setCustomerStatusId(customer.getCustomerStatus().getId());
        dto.setTotalSpent(customer.getTotalSpent());
        return dto;
    }

    public Customer toEntity(CustomerDto dto){
        if(dto == null){
            return null;
        }

        Customer customer = new Customer();
        //customer.setCustomerStatus();
        customer.setTotalSpent(dto.getTotalSpent());

        return customer;
    }
}
