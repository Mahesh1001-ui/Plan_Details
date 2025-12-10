package com.ashokit.service;

import java.util.List;
import java.util.Map;

import com.ashokit.entity.Plan;

public interface PlanService {
	
	 public Map<Integer, String> getPlanCategories();
	 public boolean SavePlan(Plan plan);
	 public List<Plan> getAllPlan();
	 public Plan getPlanById(Integer planid);
	 public boolean updatePlanById(Plan plan); 
	 public boolean deletePlanById(Integer planid);
	 public boolean softdelete(Integer planid, String Activestatus);
	 
}
