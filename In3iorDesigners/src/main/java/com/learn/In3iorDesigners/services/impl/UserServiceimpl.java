package com.learn.In3iorDesigners.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.learn.In3iorDesigners.dtos.UserDto;
import com.learn.In3iorDesigners.entities.Role;
import com.learn.In3iorDesigners.entities.Users;
import com.learn.In3iorDesigners.enums.AppRole;
import com.learn.In3iorDesigners.repository.RoleRepository;
import com.learn.In3iorDesigners.repository.UserRepository;
import com.learn.In3iorDesigners.service.UserService;

@Service
public class UserServiceimpl implements UserService {
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserDto addUser(UserDto userDto) {
		userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
		
		Users user = modelMapper.map(userDto, Users.class);
		Role role = roleRepository.findByRoleName(AppRole.ROLE_USER).orElseThrow(()->new RuntimeException("Role not Found"));
		user.setRole(role);
		Users savedUser = userRepository.save(user);
		return modelMapper.map(savedUser, UserDto.class);
	}

	@Override
	public UserDto addAdmin(UserDto userDto) {
		
		return null;
	}

	@Override
	public UserDto updateUser(UserDto userDto, Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getUserById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(Integer id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean checkEmailExists(String email) {
		// TODO Auto-generated method stub
		return false;
	}

}
