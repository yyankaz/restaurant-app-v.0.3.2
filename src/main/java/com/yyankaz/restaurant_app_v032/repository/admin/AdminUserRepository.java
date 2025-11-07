package com.yyankaz.restaurant_app_v032.repository.admin;

import com.yyankaz.restaurant_app_v032.model.userflow.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminUserRepository extends JpaRepository<User, Long> {
}
