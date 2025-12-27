package com.elvinabbasov.springboot.Employee.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;


@Entity
public class Authority implements GrantedAuthority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long authorityId;

    private String authority;

    public Authority() {}

    public Authority(String authority) {
        this.authority = authority;
    }

    @Override
    public String getAuthority() {
        return authority;
    }
}
