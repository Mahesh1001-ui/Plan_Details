package com.ashokit.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Plan_Category")
public class PlanCategory {
	
	@Id
	@GeneratedValue
	@Column(name="Category_Id")
	private Integer categoryId;
	@Column(name="Category_Name")
	private String categoryName;
	
	@Column(name="Active_SW")
	private String ActiveSW;
	
	@Column(name="Created_By")
	private String CreatedBy;
	@Column(name="Updated_By")
	private String UpdatedBy;
	
	@Column(name="Created_Time")
	private LocalDate CreatedTime;
	@Column(name="Updated_Time")
	private LocalDate UpdatedTime;

}
