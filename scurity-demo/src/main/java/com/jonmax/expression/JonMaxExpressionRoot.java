package com.jonmax.expression;

import com.jonmax.domain.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("jonEX")
public class JonMaxExpressionRoot {
    public boolean hasAnyAuthority(String authority){
        //获取用户的当前权限
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        List<String> permissions = loginUser.getPermissions();
        //判断用户集合中是否存在authority权限
        return permissions.contains(authority);
    }
}
