package com.hexaware.maverickbank.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.maverickbank.dto.UserDTO;
import com.hexaware.maverickbank.entity.User;
import com.hexaware.maverickbank.exception.UserNotFoundException;
import com.hexaware.maverickbank.repository.UserRepository;
import com.hexaware.maverickbank.service.IUserService;

@Service
public class UserServiceImpl implements IUserService {

	@Autowired
	private UserRepository userRepo;

	@Override
	public UserDTO registerUser(UserDTO userDTO) {

		User user = new User();

		user.setUsername(userDTO.getUsername());
		user.setEmail(userDTO.getEmail());
		user.setPassword(userDTO.getPassword());
		user.setRole(userDTO.getRole());

		user.setIsActive(true);

		User savedUser = userRepo.save(user);

		userDTO.setUserId(savedUser.getUserId());

		return userDTO;
	}

	@Override
	public UserDTO getUserById(Integer userId) {

		User user = userRepo.findById(userId)
				.orElseThrow(() -> new UserNotFoundException(
						"User Not Found With Id : " + userId));

		UserDTO dto = new UserDTO();

		dto.setUserId(user.getUserId());
		dto.setUsername(user.getUsername());
		dto.setEmail(user.getEmail());
		dto.setPassword(user.getPassword());
		dto.setRole(user.getRole());

		return dto;
	}

	@Override
	public List<UserDTO> getAllUsers() {

		List<User> users = userRepo.findAll();

		List<UserDTO> dtoList = new ArrayList<>();

		for (User user : users) {

			UserDTO dto = new UserDTO();

			dto.setUserId(user.getUserId());
			dto.setUsername(user.getUsername());
			dto.setEmail(user.getEmail());
			dto.setPassword(user.getPassword());
			dto.setRole(user.getRole());

			dtoList.add(dto);
		}

		return dtoList;
	}

	@Override
	public UserDTO updateUser(Integer userId,UserDTO userDTO) {

		User user = userRepo.findById(userId)
				.orElseThrow(() -> new UserNotFoundException(
						"User Not Found With Id : " + userId));

		user.setUsername(userDTO.getUsername());
		user.setEmail(userDTO.getEmail());
		user.setPassword(userDTO.getPassword());
		user.setRole(userDTO.getRole());

		userRepo.save(user);

		userDTO.setUserId(userId);

		return userDTO;
	}

	@Override
	public String deleteUser(Integer userId) {

		User user = userRepo.findById(userId)
				.orElseThrow(() -> new UserNotFoundException(
						"User Not Found With Id : " + userId));

		userRepo.delete(user);

		return "User Deleted Successfully";
	}
}