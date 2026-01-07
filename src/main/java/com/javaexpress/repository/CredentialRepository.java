package com.javaexpress.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaexpress.model.Credential;

public interface CredentialRepository extends JpaRepository<Credential, Integer>{

	//DSL - Domain Specific Language
	//input : String , datatype of username
	//output: Object of Credential -> Optional(Java 8 feature) or
	// if the username is not unique in the DB then List of Credential Object
	
	Optional<Credential> findByUsername(String username);
}
