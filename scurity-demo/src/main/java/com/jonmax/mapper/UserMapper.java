package com.jonmax.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jonmax.domain.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
