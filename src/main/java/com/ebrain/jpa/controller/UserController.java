package com.ebrain.jpa.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ebrain.jpa.entity.User;
import com.ebrain.jpa.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping("/create")
	public User createUser(@RequestBody User user) {
		user.setCreateDate(LocalDateTime.now());
		userService.saveUser(user);
		return user;
		
	}
	
	@GetMapping(value ="/get-all")
	public List<User> getAllUsers(){
		return userService.getAll();
	}
	@GetMapping(value ="/search/{name}")
	public List<User> searchUserByName(@PathVariable("name")String name){
		return userService.searchAllUsersByName(name);
	}
	
	@GetMapping(value ="/get/{id}")
	public User getByID(@PathVariable("id") UUID id){
		
		Optional<User> userOptional = userService.getByID(id);
		return userOptional.get();
	}
	
}
