package com.yyankaz.restaurant_app_v032.model.userflow;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Customer extends User{
    @Id
    @GeneratedValue
    private Long id;
    private Double totalSpent = 0.0;
    private CustomerStatus customerStatus;
}
