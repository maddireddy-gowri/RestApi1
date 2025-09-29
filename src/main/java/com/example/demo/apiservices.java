package com.example.demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Tells that this class is the controller class for searching response to request
@RequestMapping("/Student") //to indicate the path
public class apiservices 
{
	
	Student student;
	// getting the student details
	@GetMapping("{sid}")
	public Student poststudentdetails(String sid) {
		return student;
    	
    }
	
	
	// Creating and getting the student details
	@PostMapping
	public String Createstudentdetails(@RequestBody Student student) 
	{
		this.student= student;
		return "postMapping is working";
	}
	
	
	//Update and returning the student details
	@PutMapping
	public String Updatestudentdetails(@RequestBody Student student) 
	{
		this.student= student;
		return "put Mapping is working";
	}
	
	//Deleting and returning the student details
	@DeleteMapping("{sid}") // according to id the record is deleted
	public String Deletestudentdetails(String sid) 
	{
		this.student= null;
		return "Delete Mapping is working";
	}
}
