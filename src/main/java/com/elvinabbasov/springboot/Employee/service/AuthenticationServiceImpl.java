package com.elvinabbasov.springboot.Employee.service;

import com.elvinabbasov.springboot.Employee.repository.AuthorityRepository;
import com.elvinabbasov.springboot.Employee.repository.UserRepository;
import com.elvinabbasov.springboot.Employee.entity.Authority;
import com.elvinabbasov.springboot.Employee.entity.User;
import com.elvinabbasov.springboot.Employee.request.AuthenticationRequest;
import com.elvinabbasov.springboot.Employee.request.RegisterRequest;
import com.elvinabbasov.springboot.Employee.response.AuthenticationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public AuthenticationServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService, AuthorityRepository authorityRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authorityRepository = authorityRepository;
    }

    @Override
    @Transactional
    public void register(RegisterRequest input) throws Exception {

        if (isEmailTaken(input.getEmail())) {
            throw new Exception("Email already taken");
        }
        User user = buildNewUser(input);
        userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthenticationResponse login(AuthenticationRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
//        );
//
//        User user = userRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

//        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
//                user.getEmail(),
//                user.getPassword(),
//                user.getAuthorities()
//        );

        String jwtToken = jwtService.generateToken(new HashMap<>(), userDetails);

        return new AuthenticationResponse(jwtToken);
    }

    private boolean isEmailTaken(String email) {
        return userRepository.findByEmail(email).isPresent();
    }



    private User buildNewUser(RegisterRequest input) {
        User user = new User();
        user.setId(0);
        user.setFirstName(input.getFirstName());
        user.setLastName(input.getLastName());
        user.setEmail(input.getEmail());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setAuthorities(initialAuthority());
        return user;
    }

    @Autowired
    private AuthorityRepository authorityRepository;



    private List<Authority> initialAuthority() {

        boolean isFirstUser = userRepository.count() == 0;
        List<Authority> authorities = new ArrayList<>();

        Authority employeeRole = authorityRepository
                .findByAuthority("ROLE_EMPLOYEE")
                .orElseThrow(() ->
                        new RuntimeException("ROLE_EMPLOYEE not found in database")
                );

        authorities.add(employeeRole);

        if (isFirstUser) {
            Authority adminRole = authorityRepository
                    .findByAuthority("ROLE_ADMIN")
                    .orElseThrow(() ->
                            new RuntimeException("ROLE_ADMIN not found in database")
                    );
            authorities.add(adminRole);
        }

        return authorities;
    }


}
