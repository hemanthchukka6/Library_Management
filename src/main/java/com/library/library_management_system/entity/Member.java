package com.library.library_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="members")
public class Member {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message="Name is mandatory")
	private String name;
	@NotBlank(message="email is mandatory")
	@Email(message="email should be valid")
	@Column(unique=true)
	private String email;
	
	@NotBlank(message="phone number is mandatory")
	private String phone;
	
}
