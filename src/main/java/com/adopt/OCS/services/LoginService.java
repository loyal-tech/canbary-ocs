package com.adopt.OCS.services;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.adopt.OCS.helper.LoginDto;

public interface LoginService extends UserDetailsService{

    String login(LoginDto loginData);
    
}
