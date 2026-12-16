package com.parenthook.loginmodule.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parenthook.loginmodule.entity.User;


public  interface UserRepository extends JpaRepository<User, Long> {

    Optional<User>findByEmail(String email);

    Optional<User> findByMobileNumber(String mobileNumber);
    
}
