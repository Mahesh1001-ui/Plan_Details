package com.ashokit.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.entity.Plan;
import com.ashokit.entity.PlanCategory;
import com.ashokit.repo.PlanCategoryRepo;
import com.ashokit.repo.PlanRepo;

@Service
public class PlanSeviceIMPL implements PlanService{
	
	@Autowired
	private PlanRepo PlanRepo;

	@Autowired
	private PlanCategoryRepo PlanCategoryRepo;
	
	@Override
	public Map<Integer, String> getPlanCategories() {
	    List<PlanCategory> categories = PlanCategoryRepo.findAll(); // use instance, not class
	    Map<Integer, String> categoriesMap = new HashMap<>();
	    categories.forEach(category -> {
	    	categoriesMap.put(category.getCategoryId(), category.getCategoryName());
	    });
	    return categoriesMap;
	}


	@Override
	public boolean SavePlan(Plan plan) {
		Plan saved = PlanRepo.save(plan);
		return saved.getPlanId() != null;
	}

	@Override
	public List<Plan> getAllPlan() {
		return PlanRepo.findAll();
	}

	@Override
	public Plan getPlanById(Integer planid) {
		Optional<Plan> planbyId = PlanRepo.findById(planid);
		if (planbyId.isPresent()) {
			return planbyId.get() ;
		}
		return null;
	}

	@Override
	public boolean updatePlanById(Plan plan) {
		Plan updateplan = PlanRepo.save(plan);
		return updateplan.getPlanId() != null;
	}

	@Override
	public boolean deletePlanById(Integer planid) {
		boolean status = false;
		try {
			PlanRepo.deleteById(planid);
			return status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public boolean softdelete(Integer planid, String Activestatus) {
		Optional<Plan> findbyId = PlanRepo.findById(planid);
		if (findbyId.isPresent()) {
			Plan plan = findbyId.get();
			plan.setActivesw(Activestatus);
			PlanRepo.save(plan);
			return true;
		}
		return false;
	}

	
}
