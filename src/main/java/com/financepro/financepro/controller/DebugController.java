package com.financepro.financepro.controller;

import java.util.Collection;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DebugController {

    @GetMapping("/debug/role")
    public Collection<? extends GrantedAuthority> role(
            Authentication authentication) {

        return authentication.getAuthorities();
    }
}