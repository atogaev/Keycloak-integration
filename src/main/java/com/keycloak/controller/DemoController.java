package com.keycloak.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Abduhoshim
 * @since 11/02/2026
 */
@RestController
@RequestMapping(path = "api/v1/demo")
public class DemoController {

    @GetMapping
    @PreAuthorize("hasRole('user')")
    String getHello() {
        return "Hello World";
    }

    @GetMapping(path = "hello-2")
    @PreAuthorize("hasRole('admin')")
    String getHello2() {
        return "Hello 2";
    }
}
