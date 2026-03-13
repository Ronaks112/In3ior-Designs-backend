package com.learn.In3iorDesigners.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.In3iorDesigners.entities.Users;
import com.learn.In3iorDesigners.entities.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {
	
	Optional<Users> findByEmail(String email);
	
	Boolean existsByEmail(String email);
	

}
