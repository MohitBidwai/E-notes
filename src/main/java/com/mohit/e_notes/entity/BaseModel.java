package com.mohit.e_notes.entity;

import java.util.Date;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass

public abstract class BaseModel {

	private Boolean isActive;
	private Boolean isDeleted;
	
	@CreatedBy
	private Integer createdBy;
	@CreatedDate
	private Date createdOn;
	
	@LastModifiedBy
	private Integer updatedBy;
	
	@LastModifiedDate
	private Date updatedOn;
}
