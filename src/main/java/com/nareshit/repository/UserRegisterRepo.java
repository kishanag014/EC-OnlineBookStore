package com.nareshit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nareshit.entity.UserRegister;

@Repository
public interface UserRegisterRepo extends JpaRepository<UserRegister, Long> {
	public UserRegister findByEmail(String email);

}
