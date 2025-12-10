package com.ashokit.entity;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Plan_Master")
public class Plan {
	
	@Id
	@GeneratedValue
	@Column(name="Plan_Id")
	private Integer PlanId;
	
	@Column(name="Plan_Name")
	private String PlanName;
	
	@Column(name="Plan_Start_Date")
	private String planStartDate;
	
	@Column(name="Plan_End_Date")
	private String planEndDate;
	
	@Column(name="Active_SW")
    private String Activesw;
   
    @Column(name="Created_By")
    private String CreatedBy;
    
    @Column(name="Updated_By")
    private String UpdatedBy;
   
    @Column(name="Created_Time", updatable = false)
    private LocalTime CreatedTime;
    
    @Column(name="Updated_Time", updatable = false)
    private LocalTime UpdatedTime;
	

}
