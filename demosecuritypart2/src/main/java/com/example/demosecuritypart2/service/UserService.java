package com.example.demosecuritypart2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demosecuritypart2.jpa.Usersrepo;
import com.example.demosecuritypart2.model.Users;

@Service
public class UserService {
	@Autowired
	Usersrepo repo;

	BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

	public void addUser(Users user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));// setPassword to Bcrypt.encode users password
		repo.save(user);
	}
}
