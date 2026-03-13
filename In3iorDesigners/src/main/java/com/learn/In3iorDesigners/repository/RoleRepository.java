package com.learn.In3iorDesigners.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.In3iorDesigners.entities.Role;
import com.learn.In3iorDesigners.enums.AppRole;


public interface RoleRepository extends JpaRepository<Role , Integer>{
	
	Optional<Role> findByRoleName(AppRole roleName);

}
