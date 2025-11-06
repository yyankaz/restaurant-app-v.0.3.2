package com.yyankaz.restaurant_app_v032.model.userflow;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Guest extends User{
    @Id
    @GeneratedValue
    private Long id;
}
