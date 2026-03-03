package com.example.demosecuritypart2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HomeController {
	@GetMapping("/public/home")
	public String homepage(HttpServletRequest res) {
		return "welcome to homepage " + res.getSession().getId();
	}

	@GetMapping("admin/about")
	public String aboutPage() {
		return "about page";
	}

}
