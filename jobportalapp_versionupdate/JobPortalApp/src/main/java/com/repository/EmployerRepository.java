package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.entities.Employer;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, String> {

	List<Employer> findByIndustry(String industry);

	@Query("select distinct e from Employer e join e.jobPostingsList j where j.title = :title")
	List<Employer> findByJobTitle(@Param("title") String title);

	@Query("select e.employerId, count(j) from Employer e left join e.jobPostingsList j group by e.employerId")
	List<Object[]> countJobsEmployerWise();
}
