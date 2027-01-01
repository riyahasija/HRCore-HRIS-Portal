package com.workSync.workSync.services;

import com.workSync.workSync.dtos.RegisterRequestDTO;
import com.workSync.workSync.dtos.UserRole;
import com.workSync.workSync.exceptions.EmailAlreadyExistsException;
import com.workSync.workSync.exceptions.InvalidEmailException;
import com.workSync.workSync.exceptions.UserAlreadyExistsException;
import com.workSync.workSync.models.User;
import com.workSync.workSync.repositories.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class AuthService {
    @Autowired
    com.workSync.workSync.repositories.AuthRepository authRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    public void Register(RegisterRequestDTO reg){
        String username=reg.getUsername();
        String pass=reg.getPass();
        String email=reg.getEmail();
        String phone=reg.getPhone();
        UserRole userRole = reg.getRole();
        User user=authRepository.findByUsername(username);
        User em=authRepository.findByEmail(email);
        if(user!=null){
            throw new UserAlreadyExistsException();
        }
        if(em!=null){
            throw new EmailAlreadyExistsException();
        }
        if(!isEmailValid(email)){
            throw new InvalidEmailException();
        }
        authRepository.Register(username,encode(pass),email,phone,userRole);
    }
    private String encode(String pwd){
        return passwordEncoder.encode(pwd);
    }
    private boolean isEmailValid(String email){
        String REGEX="^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern=Pattern.compile(REGEX);
        Matcher matcher= pattern.matcher(email);
        return matcher.matches();
    }
    public int getCurrentUserByID(UserDetails userDetails){
        User user = authRepository.findByUsername(userDetails.getUsername());
        return user.getId();

    }
}

