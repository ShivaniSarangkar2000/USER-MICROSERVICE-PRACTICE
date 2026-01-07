package com.javaexpress.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.UserDto;
import com.javaexpress.service.UserService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(value="/api/users")
@Slf4j //for logging
public class UserController {
	
	@Autowired
	 private UserService userService;
	
	@PostMapping
	public ResponseEntity<UserDto> save(@RequestBody UserDto userDto) {
		log.info("UserController::save"); //it will print the logs in console //just like we check output in core java using System.out.println();
		UserDto dbUser = userService.save(userDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(dbUser);//201
	}
	
	@GetMapping("/{userId}") //dynamic variable in REST API
	public ResponseEntity<UserDto> findById(@PathVariable Integer userId) {
		log.info("UserController :: fetch user details"); //which class and which method/functionality
		return ResponseEntity.ok(userService.findById(userId)); //200
	}
	
	@PutMapping("/{userId}")
	public  ResponseEntity<UserDto> update(@PathVariable Integer userId, @RequestBody UserDto userDto) {
		log.info("UserController :: update userId={}, userDto={}", userId, userDto);
		return ResponseEntity.ok(userService.update(userId, userDto));//200
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<Boolean> delete(@PathVariable Integer userId) {
		log.info("UserController :: delete");
		userService.deleteById(userId);
		return ResponseEntity.ok(true);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
