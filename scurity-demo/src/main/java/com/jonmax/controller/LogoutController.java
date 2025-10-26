package com.jonmax.controller;

import com.jonmax.domain.ResponseResult;
import com.jonmax.service.LogOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogoutController {
    @Autowired
    private LogOutService logOutService;

    @GetMapping("/user/logout")
    public ResponseResult logout(){
        return logOutService.logout();
    }
}
