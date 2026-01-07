package com.javaexpress.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaexpress.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

	//fetch user details by username
	//input : username (String)
	//output: User (Object) //if we fetch User we will get Credential also
	
	Optional<User> findByCredentialUsername(String username); //credential.username , camalCase, Bidirectional relationship
	//From Credential you can fetch the data and from User also you can fetch the data
	
	
	
}
