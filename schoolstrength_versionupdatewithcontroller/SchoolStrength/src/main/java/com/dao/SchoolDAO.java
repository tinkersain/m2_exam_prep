package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bean.School;
import com.bean.Student;
import com.repository.SchoolRepository;
import com.repository.StudentRepository;

@Service
public class SchoolDAO {

	@Autowired
	private SchoolRepository schoolRepository;

	@Autowired
	private StudentRepository studentRepository;

	public School addSchool(School school){
		return schoolRepository.save(school);
	}

	public List<Student> registerStudentToSchool(String schoolId, List<Student> students ) {
		School school = schoolRepository.findById(schoolId).orElseThrow();
		for (Student student : students) {
			student.setSchool(school);
		}
		return studentRepository.saveAll(students);
	}

	public List<School> schoolWithMaximumStudents(String city){
		return schoolRepository.findSchoolsWithMaxStudents(city);
	}
}
