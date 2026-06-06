package com.employee.leaveManagement.Service;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.employee.leaveManagement.Entity.Users;
import com.employee.leaveManagement.Exceptions.IdNotFoundException;
import com.employee.leaveManagement.Repository.UsersRepo;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{

    @Autowired
    private UsersRepo repo;

    @Override
    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException{
        Users user = repo.findByEmailId(emailId)
           .orElseThrow(() -> new IdNotFoundException("User with given emailId not found " + emailId));

        
        return User
            .withUsername(emailId)
            .password(user.getPassword())
            .authorities("ROLE_" + user.getRole())
            .build();
    }

}