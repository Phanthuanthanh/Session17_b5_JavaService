package com.example.b5.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class DummyUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("player".equals(username)) {
            return new User("player", "{noop}123", Collections.singletonList(new SimpleGrantedAuthority("ROLE_PLAYER")));
        } else if ("mod".equals(username)) {
            return new User("mod", "{noop}123", Collections.singletonList(new SimpleGrantedAuthority("ROLE_MODERATOR")));
        } else if ("admin".equals(username)) {
            return new User("admin", "{noop}123", Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")));
        }
        throw new UsernameNotFoundException("Không tìm thấy user");
    }
}