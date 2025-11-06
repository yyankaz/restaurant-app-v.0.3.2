package com.yyankaz.restaurant_app_v032.model.userflow;

import com.yyankaz.restaurant_app_v032.model.OrderBasket;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
public class User {
    @Id
    private Long id;
    private Set<Role> roles;
    private String firstName;
    private String lastName;
    private LocalDateTime birthDate;
    private String phoneNumber;
    private String email;
    private String login;
    private String password;
    private List<OrderBasket> orders;
}
