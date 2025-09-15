package com.ey.security;
 
import java.util.Collections;
 
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
 
import com.ey.entity.User;
import com.ey.repository.UserRepo;
 
@Service
public class CustomUserDetailsService implements UserDetailsService {
 
    private final UserRepo userRepo;
 
    public CustomUserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
 
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepo.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
     
       
        GrantedAuthority authority = new SimpleGrantedAuthority(user.getRole().toString());
     
        System.out.println("Authorities for user " + user.getEmail() + ": " + authority.getAuthority());
     
        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            Collections.singleton(authority)
        );
    }
     
}
 