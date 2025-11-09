package com.dunte.demo.mapper;

import com.dunte.demo.dto.request.UserCreationRequest;
import com.dunte.demo.dto.request.UserUpdateRequest;
import com.dunte.demo.dto.response.UserResponse;
import com.dunte.demo.entity.User;
import org.mapstruct.MapMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreationRequest request);
    UserResponse toUserResponse(User user);
    void updateUser(@MappingTarget User user , UserUpdateRequest request);
}
