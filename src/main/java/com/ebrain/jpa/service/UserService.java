package com.ebrain.jpa.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ebrain.jpa.entity.User;
import com.ebrain.jpa.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	
	public void saveUser(User user) {
		userRepository.save(user);
	}


	




	public List<User> getAll() {
		return (List<User>) userRepository.findAll();
	
	}







	public List<User> searchAllUsersByName(String name) {
	
		return userRepository.findAllByUserName(name);
		
	}








	public Optional<User> getByID(UUID id) {
		return userRepository.findById(id);
	}






}
