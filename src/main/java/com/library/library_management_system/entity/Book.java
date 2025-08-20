package com.library.library_management_system.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "books")
public class Book {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@NotBlank(message="Title can't be empty")
	@Size(max=100, message="Title should not exceed 100 characters")
	private String title;
	
	@NotBlank(message="Author can't be empty")
	private String author;
	
	@NotBlank(message="ISBN can't be empty")
	 @Column(unique = true)
	private String isbn;
	
	private int quantity;
}
