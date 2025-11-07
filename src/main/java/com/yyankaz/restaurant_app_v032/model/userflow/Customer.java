package com.yyankaz.restaurant_app_v032.model.userflow;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class Customer extends User{
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount of total spent must be greater than 0")
    private Double totalSpent = 0.01;
    private CustomerStatus customerStatus;
}
