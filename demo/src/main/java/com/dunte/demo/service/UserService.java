package com.dunte.demo.service;

import com.dunte.demo.dto.request.UserCreationRequest;
import com.dunte.demo.dto.request.UserUpdateRequest;
import com.dunte.demo.dto.response.UserResponse;
import com.dunte.demo.entity.User;
import com.dunte.demo.exception.AppException;
import com.dunte.demo.exception.ErrorCode;
import com.dunte.demo.mapper.UserMapper;
import com.dunte.demo.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {

    UserRepository userRepository;
    UserMapper userMapper;
    public User createUser(UserCreationRequest request) {
        if(userRepository.existsByUsername(request.getUsername()))
        {
            throw new AppException(ErrorCode.USER_EXISTED);
        }
        User user = userMapper.toUser(request);

        return userRepository.save(user);
    }
    public UserResponse updateUser(String userId, UserUpdateRequest request)
    {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userMapper.updateUser(user,request);

        return userMapper.toUserResponse(userRepository.save(user));
    }

    public void deleteUser(String userId)
    {
        userRepository.deleteById(userId);
    }
    public List<User> getUser(){
        return  userRepository.findAll();
    }

    public UserResponse getUser(String id){
        return userMapper.toUserResponse(userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found")));
    }
}
