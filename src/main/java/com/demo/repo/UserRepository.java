package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {

}
