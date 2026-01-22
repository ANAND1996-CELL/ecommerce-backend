package com.company.service;

import java.util.List;

import com.company.dto.UserRequestDTO;
import com.company.dto.UserResponseDTO;

public interface UserService {
	List<UserResponseDTO>getAllUsers();
	
	UserResponseDTO getUserById(Long id);
	
	UserResponseDTO createUser(UserRequestDTO dto);
	
	UserResponseDTO updateUser(Long id, UserRequestDTO dto);
	
	void deleteUser(Long id);
	
}
