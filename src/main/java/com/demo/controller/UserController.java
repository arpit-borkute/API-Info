package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Users;
import com.demo.service.UserService;

@RestController
@RequestMapping("/alltype/post")
public class UserController {

	@Autowired
	private UserService userService;

	// 1. POST using @RequestBody ==> http://localhost:8080/alltype/post/body (raw
	// json body)
	@PostMapping("/body")
	public Users createUser(@RequestBody Users users) {
		return userService.saveUser(users);
	}

	// 2. POST using @RequestParam ==>
	// http://localhost:8080/alltype/post/params?name=Arpit&email=arpit@example.com
	// (key,value)
	//For POST + @RequestParam, use x-www-form-urlencoded
	//For GET + @RequestParam, use query string 
	@PostMapping("/params")
	public Users createUserWithParams(@RequestParam String name, @RequestParam String email) {
		return userService.saveUsersWithParams(name, email);
	}

	// 3. POST using @PathVariable
	// ==>http://localhost:8080/alltype/post/path/Arpit/arpit@example.com
	@PostMapping("/path/{name}/{email}")
	public Users createUserWithPath(@PathVariable String name, @PathVariable String email) {
		return userService.saveUsersWithPathVars(name, email);
	}

	// 4. POST with explicit @ResponseBody (redundant here but shown for learning)
	// ==> http://localhost:8080/alltype/post/response-body   (json body with header)
	@PostMapping("/response-body")
	@ResponseBody
	public Users createUserWithResponseBody(@RequestBody Users users) {
		return userService.saveUser(users);
	}
}
