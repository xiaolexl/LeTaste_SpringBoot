package com.itxiaole.letaste.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itxiaole.letaste.exception.BusinessException;
import com.itxiaole.letaste.mapper.UserMapper;
import com.itxiaole.letaste.pojo.User;
import com.itxiaole.letaste.pojo.dto.UserDTO;
import com.itxiaole.letaste.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public void register(UserDTO userDTO) {
        long countUser = userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUsername, userDTO.getUsername()));
        if (countUser > 0) {
            log.warn("用户名已存在：{}", userDTO.getUsername());
            throw new BusinessException("用户名已存在");
        }
        long countStudentId = userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getStudentId, userDTO.getStudentId()));
        if (countStudentId > 0){
            log.warn("学号已存在：{}", userDTO.getStudentId());
            throw new BusinessException("学号已存在");
        }
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(DigestUtils.md5DigestAsHex(userDTO.getPassword().getBytes()));

        user.setEmail(userDTO.getEmail());
        user.setStudentId(userDTO.getStudentId());
        user.setRole("user");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());

        userMapper.insert(user);
    }

    @Override
    public User login(UserDTO userDTO) {
        long countUser = userMapper.selectCount(new LambdaQueryWrapper<User>().eq(User::getUsername, userDTO.getUsername()));
        if (countUser == 0) {
            log.warn("用户不存在：{}", userDTO.getUsername());
            throw new BusinessException("用户不存在");
        }
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername, userDTO.getUsername()));
        if (!user.getPassword().equals(DigestUtils.md5DigestAsHex(userDTO.getPassword().getBytes()))) {
            log.warn("密码错误：{}", userDTO.getUsername());
            throw new BusinessException("密码错误");
        }
        log.info("用户登录成功：{}", userDTO.getUsername());
        return user;

    }
}
