package com.jonmax.service.impl;

import com.jonmax.domain.LoginUser;
import com.jonmax.domain.ResponseResult;
import com.jonmax.service.LogOutService;
import com.jonmax.utils.RedisCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class LogoutServiceImpl implements LogOutService {

    @Autowired
    private RedisCache redisCache;
    @Override
    public ResponseResult logout() {
        UsernamePasswordAuthenticationToken authenticationToken=
                (UsernamePasswordAuthenticationToken)SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authenticationToken.getPrincipal();
        String userId = loginUser.getUser().getId().toString();
        redisCache.deleteObject("login:"+userId);
        return new ResponseResult<>(200,"退出成功");
    }
}
