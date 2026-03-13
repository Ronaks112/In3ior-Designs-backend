package com.learn.In3iorDesigners.security;

import com.learn.In3iorDesigners.dtos.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
	
	private String token;
	private UserDto userDto;

}
