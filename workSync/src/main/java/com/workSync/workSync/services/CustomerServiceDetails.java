package com.workSync.workSync.services;

import com.workSync.workSync.models.User;
import com.workSync.workSync.repositories.AuthRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomerServiceDetails implements UserDetailsService {

    private final AuthRepository authRepository;
    private final JdbcTemplate jdbcTemplate;

    public CustomerServiceDetails(AuthRepository authRepository, JdbcTemplate jdbcTemplate) {
        this.authRepository = authRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        authRepository.promoteToManagerIfAssigned(username);
        User user = authRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        Integer active = jdbcTemplate.queryForObject(
                "SELECT COALESCE(active_yn, 1) FROM users WHERE user_name = ?", Integer.class, username);

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPass())
                .disabled(active != null && active == 0)
                .authorities(Collections.singletonList(
                        new SimpleGrantedAuthority("ROLE_" + user.getUserRole().name())))
                .build();
    }
}
