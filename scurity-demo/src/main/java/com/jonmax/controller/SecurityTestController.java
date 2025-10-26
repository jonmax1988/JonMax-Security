package com.jonmax.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
public class SecurityTestController {
    @GetMapping("/hi")
//    @PreAuthorize("hasAnyAuthority('system:dept:list')")
    @PreAuthorize("@jonEX.hasAnyAuthority('system:dept:list')")
    public String sayHi(){
        return "Hi Jon Max";
    }
}
