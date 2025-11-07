package com.yyankaz.restaurant_app_v032.repository.customer.view;

import com.yyankaz.restaurant_app_v032.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerMenuRepository extends JpaRepository<Menu, Long> {
}
