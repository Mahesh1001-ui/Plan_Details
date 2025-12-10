package com.ashokit.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.constatnt.appConstant;
import com.ashokit.entity.Plan;
import com.ashokit.properties.appProperties;
import com.ashokit.service.PlanService;

@RestController
public class PlanRestController {

	PlanService planservice;

	Map<String, String> messages;

	PlanRestController(PlanService planservice, appProperties appProp) {
		this.planservice = planservice;
		this.messages = appProp.getMessages();
		System.out.println(messages);
	}

	@GetMapping("/Categories")
	public ResponseEntity<Map<Integer, String>> PlanCategories() {
		Map<Integer, String> planCategories = planservice.getPlanCategories();
		return new ResponseEntity<Map<Integer, String>>(planCategories, HttpStatus.OK);

	}

	@PostMapping("/InsertPlan")
	public ResponseEntity<String> saveplan(@RequestBody Plan plan) {
		String responsemsg = appConstant.EMPTY_STRING;
		boolean savePlan = planservice.SavePlan(plan);
		if (savePlan) {
			responsemsg = messages.get(appConstant.PLAN_INSERT_SUCC);
		} else {
			responsemsg = messages.get(appConstant.PLAN_INSERT_FAIL);
		}
		return new ResponseEntity<>(responsemsg, HttpStatus.CREATED);
	}

	@GetMapping("/ViewPlan")
	public ResponseEntity<List<Plan>> viewAllPlan() {
		List<Plan> allPlan = planservice.getAllPlan();
		return new ResponseEntity<>(allPlan, HttpStatus.OK);
	}

	@GetMapping("/Plan/{PlanId}")
	public ResponseEntity<Plan> planById(@PathVariable Integer planid) {
		Plan planById = planservice.getPlanById(planid);
		return new ResponseEntity<>(planById, HttpStatus.OK);
	}

	@PutMapping("/Plan/{planId}")
	public ResponseEntity<String> updatePlanById(@RequestBody Plan plan) {
		String msg = appConstant.EMPTY_STRING;
		boolean updated = planservice.updatePlanById(plan);
		if (updated) {
			msg = messages.get(appConstant.PLAN_UPDATE_SUCC);
		} else {
			msg = messages.get(appConstant.PLAN_UPDATE_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}

	@DeleteMapping("/plan/{deletePlan}")
	public ResponseEntity<String> deleteplanbyid(@PathVariable Integer planid) {
		String msg = appConstant.EMPTY_STRING;
		boolean deletePlanById = planservice.deletePlanById(planid);
		if (deletePlanById) {
			msg = messages.get(appConstant.PLAN_DELETE_SUCC);
		} else {
			msg = messages.get(appConstant.PLAN_DELETE_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}

	@PutMapping("/Status_Change/{planid}/{status}")
	public ResponseEntity<String> statuschange(@PathVariable Integer planid, String Activestatus) {
		String msg = appConstant.EMPTY_STRING;
		boolean softdelete = planservice.softdelete(planid, Activestatus);
		if (softdelete) {
			msg = messages.get(appConstant.PLAN_STATUS_CHANGE_SUCC);
		} else {
			msg = messages.get(appConstant.PLAN_STATUS_CHANGE_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}

}
