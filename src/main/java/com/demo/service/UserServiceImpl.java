package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.Users;
import com.demo.repo.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository repository;

	@Override
	public Users saveUser(Users users) {
		// TODO Auto-generated method stub
		return repository.save(users);
	}

	@Override
	public Users saveUsersWithParams(String name, String email) {
		Users users = new Users();
		users.setName(name);
		users.setEmail(email);
		return repository.save(users);
	}

	@Override
	public Users saveUsersWithPathVars(String name, String email) {
		Users users = new Users();
		users.setName(name);
		users.setEmail(email);
		return repository.save(users);
	}

}
