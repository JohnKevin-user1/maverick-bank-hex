package com.hexaware.maverickbank.service;

import java.util.List;

import com.hexaware.maverickbank.dto.UserDTO;

public interface IUserService {

    UserDTO registerUser(UserDTO userDTO);

    UserDTO getUserById(Integer userId);

    List<UserDTO> getAllUsers();

    UserDTO updateUser(Integer userId,UserDTO userDTO);

    String deleteUser(Integer userId);
}