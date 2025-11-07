package com.yyankaz.restaurant_app_v032.dto;

import com.yyankaz.restaurant_app_v032.model.OrderBasket;
import com.yyankaz.restaurant_app_v032.model.userflow.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private Set<Role> roles;
    private String firstName;
    private String lastName;
    private LocalDateTime birthDate;
    private String phoneNumber;
    private String email;
    private String login;
    private List<Long> ordersId;
}
