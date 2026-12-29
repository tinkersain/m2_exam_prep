package com.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Employer {

	@Id
	private String employerId;

	private String companyName;
	private String industry;
	private String location;

	@OneToMany(mappedBy = "employerObj")
	@JsonIgnore
	private List<JobPost> jobPostingsList;

	public Employer() {

	}
}
