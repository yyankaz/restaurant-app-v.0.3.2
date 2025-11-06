package com.yyankaz.restaurant_app_v032.model.userflow;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class CustomerStatus {
    @Id
    @GeneratedValue
    private Long id;
    private Double discount = 0.0;
    private StatusName statusName = StatusName.REGULAR;
    private List<Customer> customers;
}
