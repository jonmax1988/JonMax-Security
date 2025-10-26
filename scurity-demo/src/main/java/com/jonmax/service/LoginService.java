package com.jonmax.service;

import com.jonmax.domain.ResponseResult;
import com.jonmax.domain.User;

public interface LoginService {
    ResponseResult login(User user);
}
