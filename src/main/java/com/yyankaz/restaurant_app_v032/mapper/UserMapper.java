package com.yyankaz.restaurant_app_v032.mapper;

import com.yyankaz.restaurant_app_v032.dto.UserDto;
import com.yyankaz.restaurant_app_v032.model.OrderBasket;
import com.yyankaz.restaurant_app_v032.model.userflow.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto toDto(User user) {
        if (user == null) {
            return null;
        }

        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setRoles(user.getRoles());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setBirthDate(user.getBirthDate());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setLogin(user.getLogin());
        dto.setEmail(user.getEmail());
        dto.setOrdersId(user.getOrders().stream().map(OrderBasket::getId).toList());
        return dto;
    }

    public User toEntity(UserDto dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setId(dto.getId());
        user.setRoles(dto.getRoles());
        user.setFirstName(dto.getFirstName());
        user.setLastName(user.getLastName());
        user.setBirthDate(dto.getBirthDate());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setLogin(dto.getLogin());
        user.setEmail(dto.getEmail());
        //user.setOrders(dto.get)
        return user;
    }
}
