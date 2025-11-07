package com.yyankaz.restaurant_app_v032.repository.customer.userflow;

import com.yyankaz.restaurant_app_v032.model.userflow.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerUserRepository extends JpaRepository<User, Long> {
}
