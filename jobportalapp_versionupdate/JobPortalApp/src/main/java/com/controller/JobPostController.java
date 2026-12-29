package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.entities.JobPost;
import com.exception.InvalidEmployerException;
import com.exception.InvalidJobPostException;
import com.service.IJobPostService;

@RestController
public class JobPostController {

	@Autowired
	private IJobPostService jobPostService;

	@PostMapping("/addJobPost/{employerId}")
	public ResponseEntity<JobPost> addJobPost(@RequestBody JobPost jobPostObj, @PathVariable String employerId) throws InvalidEmployerException {
		return new ResponseEntity<>(jobPostService.addJobPost(jobPostObj, employerId), HttpStatus.OK);
	}

	@PutMapping("/updateOfferedSalary/{jobId}/{salaryOffered}")
	public ResponseEntity<JobPost> updateOfferedSalary(@PathVariable String jobId, @PathVariable double salaryOffered) throws InvalidJobPostException{
		return new ResponseEntity<>(jobPostService.updateOfferedSalary(jobId, salaryOffered), HttpStatus.OK);
	}

	@GetMapping("/viewJobsBySalaryOffered/{salaryOffered}")
	public ResponseEntity<List<JobPost>> viewJobsBySalaryOffered(@PathVariable double salaryOffered) {
		return new ResponseEntity<>(jobPostService.viewJobsBySalaryOffered(salaryOffered), HttpStatus.OK);
	}

	@GetMapping("/viewJobsByCompanyAndLocation/{companyName}/{location}")
	public ResponseEntity<List<JobPost>> viewJobsByCompanyAndLocation(@PathVariable String companyName, @PathVariable String location) {
		return new ResponseEntity<>(jobPostService.viewJobsByCompanyAndLocation(companyName, location), HttpStatus.OK);
	}

	@DeleteMapping("/markJobPostAsClosed/{jobId}")
	public ResponseEntity<JobPost> markJobPostAsClosed(@PathVariable String jobId) throws InvalidJobPostException {
		return new ResponseEntity<>(jobPostService.markJobPostAsClosed(jobId), HttpStatus.OK);
	}

}
