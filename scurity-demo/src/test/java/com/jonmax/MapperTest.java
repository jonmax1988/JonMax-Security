package com.jonmax;

import com.jonmax.domain.User;
import com.jonmax.mapper.MenuMapper;
import com.jonmax.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

@SpringBootTest
public class MapperTest {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    public void testBCryptPasswordEncoder(){
//        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encode = passwordEncoder.encode("1234");
        String encode1 = passwordEncoder.encode("1234");
        System.out.println(encode);
        System.out.println(encode1);
        //$2a$10$9CZrT/3.WtX1VbTmL5Sqau4c1SfhglQPhd3PD8Th5/RtqaCOtKIJa
        System.out.println(passwordEncoder.matches("1234",
                "$2a$10$5eoKaDeZfAkQGN80xd77heOpbV7cnRpAwVaDoTFreaoqPX3aEoMJC"));
    }
    @Test
    public void testUserMapper(){
        List<User> users = userMapper.selectList(null);
        System.out.println(users);
    }
    @Test
    public void testSelectPermsByUserId(){
        List<String> permissions = menuMapper.selectPermsByUserId(2L);
        System.out.println(permissions);
    }
}
