package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.UserDTO;
import com.entity.User;
import com.repository.UserRepository;
@Service
public class Registration {
	@Autowired
	UserRepository uresp;
	public String registration(User u) {
	User existinguser=uresp.findByUsername(u.getUsername());
	if(existinguser!=null) {
		return "This username already exists.please enter anoter username";
	}else {
		uresp.save(u);
		return "Registartion successful";
	}
	}
	public User Login(UserDTO dto) {
		
	User	 existinguser=uresp.findByUsername(dto.getUsername());
	if(existinguser!=null) {
		if(existinguser.getPassword().equals(dto.getPassword())) {
			return existinguser;
		}else {
			return null;
		}
		
	}else {
		return null;
	}
		
	}
}
