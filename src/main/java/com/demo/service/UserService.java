package com.demo.service;

import com.demo.entity.Users;

public interface UserService {

	public Users saveUser(Users users);

	public Users saveUsersWithParams(String name, String email);

	public Users saveUsersWithPathVars(String name, String email);

}
