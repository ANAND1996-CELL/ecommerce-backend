package com.company.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {
	@NotBlank(message = "Name is mandatory")
	@Size(max=20,message = "Name must not exceed 20 character")
	private String name;
	@NotBlank(message = "Email is mandatory")
	@Email(message = "Invalid email formate")
	@Size(max=50,message = "Email must not exceed 50 character")
	private String email;
}
