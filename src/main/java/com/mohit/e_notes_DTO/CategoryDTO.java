package com.mohit.e_notes_DTO;

import java.util.Date;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {

	private Integer id;
	
	@NotBlank
	@Size(min = 5 , message = "Name must be less than or equal to 100 char")
	private String name;
	
	@Size(max = 100 , message = "Name must be less than or equal to 100 char")
	private String description;
	private Boolean isActive;
	private Date createdOn;
	private Integer updatedBy;
	private Date updatedOn;
}
