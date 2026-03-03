package com.example.demosecuritypart2.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demosecuritypart2.model.Users;

@Repository
public interface Usersrepo extends JpaRepository<Users, Integer> {
	Users getByUsername(String username);
}
