package com.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.entities.Employer;
import com.exception.InvalidEmployerException;
import com.service.IEmployerService;

@RestController
public class EmployerController {

	@Autowired
	private IEmployerService employerService;

	@PostMapping("/addEmployer")
	public ResponseEntity<Employer> addEmployer(@RequestBody Employer employerObj) {
		return new ResponseEntity<>(employerService.addEmployer(employerObj), HttpStatus.OK);
	}

	@PutMapping("/updateLocation/{employerId}/{location}")
	public ResponseEntity<Employer> updateLocation(@PathVariable String employerId, @PathVariable String location) throws InvalidEmployerException {
		return new ResponseEntity<>(employerService.updateLocation(employerId, location), HttpStatus.OK);
	}

	@GetMapping("/viewEmployerById/{employerId}")
	public ResponseEntity<Employer> viewEmployerById(@PathVariable String employerId) throws InvalidEmployerException {
		return new ResponseEntity<>(employerService.viewEmployerById(employerId), HttpStatus.OK);
	}

	@GetMapping("/viewEmployersByIndustry/{industry}")
	public ResponseEntity<List<Employer>> viewEmployersByIndustry(@PathVariable String industry) {
		return new ResponseEntity<>(employerService.viewEmployersByIndustry(industry), HttpStatus.OK);
	}

	@GetMapping("/viewEmployersByJobTitle/{title}")
	public ResponseEntity<List<Employer>> viewEmployersByJobTitle(@PathVariable String title)  {
		return new ResponseEntity<>(employerService.viewEmployersByJobTitle(title), HttpStatus.OK);
	}

	@GetMapping("/getEmployerWiseJobCount")
	public ResponseEntity<Map<String,Integer>> getEmployerWiseJobCount() {
		return new ResponseEntity<>(employerService.getEmployerWiseJobCount(), HttpStatus.OK);
	}

}
