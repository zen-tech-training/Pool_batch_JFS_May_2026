package com.zensar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user-management")
public class UserController {

	@GetMapping("/all")
	public String getAll() {
		return "Hello All";
	}
	@GetMapping("/user")
	public String getUser() {
		return "Hello User";
	}
	@GetMapping("/admin")
	public String getAdmin() {
		return "Hello Admin";
	}
}
