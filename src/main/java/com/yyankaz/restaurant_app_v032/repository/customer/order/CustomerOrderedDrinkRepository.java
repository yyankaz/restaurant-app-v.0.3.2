package com.yyankaz.restaurant_app_v032.repository.customer.order;

import com.yyankaz.restaurant_app_v032.model.OrderedDrink;
import org.hibernate.query.criteria.JpaSearchOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerOrderedDrinkRepository extends JpaRepository<OrderedDrink, Long> {
}
