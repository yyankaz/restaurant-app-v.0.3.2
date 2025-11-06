package com.yyankaz.restaurant_app_v032.model.userflow;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Guest extends User{
    @Id
    private Long id;
}
