package com.hexaware.maverickbank.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.maverickbank.dto.UserDTO;
import com.hexaware.maverickbank.service.IUserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private IUserService userService;

	@PostMapping("/add")
	public UserDTO registerUser(@Valid @RequestBody UserDTO userDTO) {

		return userService.registerUser(userDTO);
	}

	@GetMapping("/get/{userId}")
	public UserDTO getUserById(@PathVariable Integer userId) {

		return userService.getUserById(userId);
	}

	@GetMapping("/getall")
	public List<UserDTO> getAllUsers() {

		return userService.getAllUsers();
	}

	@PutMapping("/update/{userId}")
	public UserDTO updateUser(@PathVariable Integer userId, @Valid @RequestBody UserDTO userDTO) {

		return userService.updateUser(userId, userDTO);
	}

	@DeleteMapping("/delete/{userId}")
	public String deleteUser(@PathVariable Integer userId) {

		return userService.deleteUser(userId);
	}
}