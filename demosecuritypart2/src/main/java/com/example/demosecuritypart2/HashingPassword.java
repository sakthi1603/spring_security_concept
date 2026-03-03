package com.example.demosecuritypart2;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashingPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
		String plainText = "5555";
		String Hashcode = encoder.encode(plainText);
		System.out.println(Hashcode);

	}

}
