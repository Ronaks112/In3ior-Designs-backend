package com.learn.In3iorDesigners.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.learn.In3iorDesigners.entities.Users;
import com.learn.In3iorDesigners.repository.UserRepository;

@Service
public class UserDetailsImpl implements UserDetailsService {
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Users user = userRepository.findByEmail(username).orElseThrow(()->new RuntimeException("Email not found"));


		return user;
	}

}
