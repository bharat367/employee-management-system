package com.javs.ems.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.javs.ems.dto.UserRegistrationDto;
import com.javs.ems.model.User;

public interface UserService extends UserDetailsService{
	User save(UserRegistrationDto registrationDto);
}
