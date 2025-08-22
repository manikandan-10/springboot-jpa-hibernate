package com.ebrain.jpa.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ebrain.jpa.entity.User;

@Repository
public interface UserRepository extends CrudRepository<User,UUID> {

	



	public List<User> findAllByUserName(String userName);
	
	public Optional findById(UUID id);
	
}
