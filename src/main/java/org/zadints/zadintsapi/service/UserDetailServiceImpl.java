package org.zadints.zadintsapi.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.zadints.zadintsapi.dto.user.request.LoginUserDtoRequest;
import org.zadints.zadintsapi.dto.user.response.AuthResponse;
import org.zadints.zadintsapi.entity.account.RoleEntity;
import org.zadints.zadintsapi.entity.account.UserEntity;
import org.zadints.zadintsapi.enums.Permission;
import org.zadints.zadintsapi.repository.UserRepository;
import org.zadints.zadintsapi.utils.JwtUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailServiceImpl implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final UserRepository userRepository;

    public UserDetailServiceImpl(PasswordEncoder passwordEncoder, JwtUtils jwtUtils, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findUserEntityByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("El usuario " + username + " No existe"));

        List<SimpleGrantedAuthority> authority = new ArrayList<>();

        authority.add(new SimpleGrantedAuthority("ROLE_".concat(userEntity.getRole().getName())));

        Permission permission = userEntity.getRole().getPermission();

        authority.add(new SimpleGrantedAuthority(permission.name()));


        return new User(
                userEntity.getUsername(), userEntity.getPassword(),
                true, true,
                true, true, authority);
    }


    public AuthResponse loginUser(LoginUserDtoRequest userDtoRequest) {
        String username = userDtoRequest.username();
        String password = userDtoRequest.password();

        Authentication authentication = this.autenticated(username, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String accessToken = jwtUtils.createToke(authentication);
        return new AuthResponse(username, "user loged successfuly", accessToken, true);
    }

    public Authentication autenticated(String username, String password){
        UserDetails userDetails = this.loadUserByUsername(username);

        if (userDetails == null)
            throw new BadCredentialsException("Invalid username or password");

        System.out.println(
                password + " | "+ userDetails.getPassword() +
                "Password match: " +
                        passwordEncoder.matches(password, userDetails.getPassword())
        );

        if (!passwordEncoder.matches(password, userDetails.getPassword())){
            throw new BadCredentialsException("Invalid password");
        }



        return new UsernamePasswordAuthenticationToken(username, userDetails.getPassword(), userDetails.getAuthorities());
    }
}
