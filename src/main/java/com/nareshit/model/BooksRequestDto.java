package com.nareshit.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BooksRequestDto {
	@NotBlank(message="name cannot blank")
	@Schema(description = "name",example = "enter the name")
	@Column(name="name")
	private String name;
	
	@NotBlank(message="title cannot blank")
	@Schema(description = "title",example = "enter the title")
	@Column(name="title")
	private String title;
	

}
