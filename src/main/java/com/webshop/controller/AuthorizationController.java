package com.webshop.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/[controller]")
public class AuthorizationController {
    @PostMapping("/signUp")
    public String signUp()
    {
        return "";
    }

    @PostMapping("/signIn")
    public String signIn()
    {
        return "";
    }

    @PostMapping("/grant")
    public String grant()
    {
        return "";
    }
}
