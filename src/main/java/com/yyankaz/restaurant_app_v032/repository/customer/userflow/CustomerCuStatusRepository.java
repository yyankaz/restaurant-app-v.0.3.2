package com.yyankaz.restaurant_app_v032.repository.customer.userflow;

import com.yyankaz.restaurant_app_v032.model.userflow.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerCuStatusRepository extends JpaRepository<CustomerStatus, Long> {
}
