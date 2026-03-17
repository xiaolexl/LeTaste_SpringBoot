package com.itxiaole.letaste.controller;

import com.itxiaole.letaste.pojo.Result;
import com.itxiaole.letaste.pojo.User;
import com.itxiaole.letaste.pojo.dto.UserDTO;
import com.itxiaole.letaste.pojo.vo.UserVO;
import com.itxiaole.letaste.properties.JwtProperties;
import com.itxiaole.letaste.service.UserService;
import com.itxiaole.letaste.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("api/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping("/register")
    public Result register(@RequestBody UserDTO userDTO) {
        log.info("用户注册");
        userService.register(userDTO);
        return Result.success();
    }

    @PostMapping("/login")
    public Result<UserVO> login(@RequestBody UserDTO userDTO) {
        log.info("用户登录");

        User user = userService.login(userDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("role", user.getRole());
        String token = JwtUtil.createJWT(
                jwtProperties.getSecretKey(),
                jwtProperties.getExpireTime(),
                claims);
        //包装返回
        UserVO userVO = UserVO.builder()
                .id(user.getId())
                .userName(user.getUsername())
                .studentId(user.getStudentId())
                .token(token)
                .build();

        return Result.success(userVO);
    }

}
