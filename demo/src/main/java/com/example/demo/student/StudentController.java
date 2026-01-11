package com.example.demo.student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
//@RequestMapping("api/v1/students")
public class StudentController {
	
	private static final List<Student> STUDENTS = new ArrayList<> (Arrays.asList(
			new Student(1, "James Bond"),
			new Student(2, "Maria Jones"),
			new Student(3, "Anna Smith")
			));
	
	@GetMapping("/")
	public String login(HttpServletRequest request) {
		return "Welcome to spring security "+ request.getSession().getId();
	}
	
	@GetMapping("/csrf-token")
	public CsrfToken getCsrfToken(HttpServletRequest request) {
		return (CsrfToken) request.getAttribute("_csrf");
	}
	
	
	@GetMapping(path = "/{studentId}")
	public Student getStudents(@PathVariable("studentId") Integer studentId) {
		return STUDENTS.stream()
				.filter(student -> studentId.equals(student.getStudentId()))
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("Student "+ studentId+" does not exit"));

	}
	
	@PostMapping("/students")
	public List<Student> addStudent(@RequestBody Student student) {
		 STUDENTS.add(student);
		 return STUDENTS;
	}
	
	
}
