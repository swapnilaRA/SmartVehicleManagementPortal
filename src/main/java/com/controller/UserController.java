package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.dto.UserDTO;
import com.entity.User;
import com.service.Registration;

@RestController
@CrossOrigin
public class UserController {
	@Autowired
	Registration service;
	@PostMapping("/registration")
	public String registration(@RequestBody User u) {
		return service.registration(u);
		
	}
	@PostMapping("/userlogin")
	public ResponseEntity<?>login(@RequestBody UserDTO dto){
		User existinguser=service.Login(dto);
		if(existinguser!=null) {
			return ResponseEntity.ok(existinguser);
		}else {
			return ResponseEntity
			.status(HttpStatus.UNAUTHORIZED)
			.body("Invalid username or password");
		}
		
	}

}
