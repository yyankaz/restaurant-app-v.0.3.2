package com.yyankaz.restaurant_app_v032.model.userflow;

import com.yyankaz.restaurant_app_v032.model.OrderBasket;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue
    private Long id;
    @NonNull
    private Set<Role> roles;
    private String firstName;
    @NotBlank
    private String lastName;
    @NonNull
    private LocalDateTime birthDate;
    private String phoneNumber;
    private String email;
    @NotBlank
    private String login;
    @NotBlank
    private String password;
    @OneToMany
    private List<OrderBasket> orders;
}
