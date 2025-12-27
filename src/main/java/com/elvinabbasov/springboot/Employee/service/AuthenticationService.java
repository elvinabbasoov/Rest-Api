package com.elvinabbasov.springboot.Employee.service;

import com.elvinabbasov.springboot.Employee.request.AuthenticationRequest;
import com.elvinabbasov.springboot.Employee.request.RegisterRequest;
import com.elvinabbasov.springboot.Employee.response.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;
    AuthenticationResponse login(AuthenticationRequest request);
}
