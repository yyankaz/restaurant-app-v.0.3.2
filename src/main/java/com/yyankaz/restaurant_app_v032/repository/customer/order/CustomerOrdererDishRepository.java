package com.yyankaz.restaurant_app_v032.repository.customer.order;

import com.yyankaz.restaurant_app_v032.model.OrderedDish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerOrdererDishRepository extends JpaRepository<OrderedDish, Long> {
}
