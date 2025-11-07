package com.yyankaz.restaurant_app_v032.dto;

import com.yyankaz.restaurant_app_v032.model.userflow.CustomerStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CustomerDto extends UserDto{
    private Double totalSpent;
    private Long customerStatusId;
}
