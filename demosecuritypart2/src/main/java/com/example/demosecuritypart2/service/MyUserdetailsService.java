package com.example.demosecuritypart2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demosecuritypart2.jpa.Usersrepo;
import com.example.demosecuritypart2.model.UserPrincipal;
import com.example.demosecuritypart2.model.Users;

@Service
public class MyUserdetailsService implements UserDetailsService {
	@Autowired
	Usersrepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Users user = repo.getByUsername(username);
		if (user == null) {
			throw new UsernameNotFoundException("user not found");
		}
		return new UserPrincipal(user);
	}

}
