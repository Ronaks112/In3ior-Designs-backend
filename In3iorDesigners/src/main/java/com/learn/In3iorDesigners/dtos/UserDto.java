package com.learn.In3iorDesigners.dtos;

import java.util.List;

import com.learn.In3iorDesigners.entities.Order;

import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	
	
    
    private Integer id;

    private String name;
    private String email;
    private String password;

   
    private List<Order> orders;

}
