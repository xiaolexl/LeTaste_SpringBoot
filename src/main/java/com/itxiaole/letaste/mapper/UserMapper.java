package com.itxiaole.letaste.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itxiaole.letaste.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}