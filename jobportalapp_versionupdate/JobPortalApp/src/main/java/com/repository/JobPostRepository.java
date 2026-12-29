package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entities.JobPost;

@Repository
public interface JobPostRepository extends JpaRepository<JobPost, String> {

	List<JobPost> findBySalaryOfferedGreaterThanEqual(double salaryOffered);

	List<JobPost> findByEmployerObjCompanyNameAndEmployerObjLocation(String companyName, String location);
}
