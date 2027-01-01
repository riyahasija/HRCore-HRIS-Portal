package com.workSync.workSync.services;

import com.workSync.workSync.dtos.UserRole;
import com.workSync.workSync.models.User;
import com.workSync.workSync.repositories.AuthRepository;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CustomerServiceDetailsTest {

    @Test
    void reconcilesManagerRoleBeforeLoadingUserAuthorities() {
        AuthRepository authRepository = mock(AuthRepository.class);
        JdbcTemplate jdbcTemplate = mock(JdbcTemplate.class);
        User manager = new User();
        manager.setUsername("manager");
        manager.setPass("encoded");
        manager.setUserRole(UserRole.MANAGER);
        when(authRepository.findByUsername("manager")).thenReturn(manager);
        when(jdbcTemplate.queryForObject(anyString(), eq(Integer.class), eq("manager")))
                .thenReturn(1);

        CustomerServiceDetails service =
                new CustomerServiceDetails(authRepository, jdbcTemplate);

        var userDetails = service.loadUserByUsername("manager");

        assertTrue(userDetails.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_MANAGER")));
        var calls = inOrder(authRepository);
        calls.verify(authRepository).promoteToManagerIfAssigned("manager");
        calls.verify(authRepository).findByUsername("manager");
    }
}
