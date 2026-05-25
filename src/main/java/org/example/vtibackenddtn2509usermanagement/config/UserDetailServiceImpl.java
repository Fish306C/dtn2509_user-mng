package org.example.vtibackenddtn2509usermanagement.config;

import lombok.RequiredArgsConstructor;
import org.example.vtibackenddtn2509usermanagement.repository.IUserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailsService
{
    private final IUserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        org.example.vtibackenddtn2509usermanagement.entity.User user = userRepository.findByUsername(username);
        if (user == null)
            throw new UsernameNotFoundException("User not found!");

        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        return new User(
                user.getUsername(),
                bCryptPasswordEncoder.encode(user.getPassword()),
                Collections.singletonList(new SimpleGrantedAuthority(toRoleAuthority(user.getRole())))
        );

    }

    private String toRoleAuthority(String role)
    {
        if (role.startsWith("ROLE_"))
        {
            return role;
        }
        return "ROLE_" + role;
    }
}
