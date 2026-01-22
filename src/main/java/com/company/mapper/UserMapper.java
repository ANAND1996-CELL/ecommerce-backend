package com.company.mapper;

import com.company.dto.UserRequestDTO;
import com.company.dto.UserResponseDTO;
import com.company.entity.User;

public class UserMapper {
//UserRequestDTO to Entity
	public static User toEntity(UserRequestDTO dto) {
		User user=new User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		return user;
	}
	//Entity to UserResponseDTO
	public static UserResponseDTO toDTO(User user) {
		UserResponseDTO dto=new UserResponseDTO();
		dto.setId(user.getId());
		dto.setName(user.getName());
		dto.setEmail(user.getEmail());
		return dto;
	}
}
