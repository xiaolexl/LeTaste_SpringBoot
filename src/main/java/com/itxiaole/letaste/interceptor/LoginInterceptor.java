package com.itxiaole.letaste.interceptor;

import com.itxiaole.letaste.annotation.RequireRole;
import com.itxiaole.letaste.context.BaseContext;
import com.itxiaole.letaste.exception.BusinessException;
import com.itxiaole.letaste.properties.JwtProperties;
import com.itxiaole.letaste.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Slf4j
public class LoginInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //判断当前拦截到的是 Controller 的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            //当前拦截到的不是动态方法，直接放行
            return true;
        }

        //1、从请求头中获取令牌
        String token = request.getHeader(jwtProperties.getTokenName());

        //2、校验令牌
        try {
            log.info("jwt 校验:{}", token);
            Claims claims = JwtUtil.parseJWT(jwtProperties.getSecretKey(), token);
            Long userId = Long.valueOf(claims.get("userId").toString());
            String role = (String) claims.get("role");
            if(role == null) role = "user"; // 防止旧 token 报错，默认为普通用户

            log.info("jwt 校验通过：userId={}, role={}", userId, role);
            BaseContext.setCurrentId(userId);
            BaseContext.setCurrentRole(role);

            // 3. 权限校验
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            RequireRole requireRole = handlerMethod.getMethodAnnotation(RequireRole.class);
            if (requireRole != null) {
                String requiredRole = requireRole.value();
                // 如果需要 admin，但当前用户不是 admin，抛异常
                // 这里做简单判断：如果注解要求 admin，而当前角色不是 admin，则拒绝
                // 如果以后有更多角色，可以扩展逻辑
                if ("admin".equals(requiredRole) && !"admin".equals(role)) {
                    throw new BusinessException("权限不足");
                }
            }

            //4、通过，放行
            return true;
        } catch (BusinessException e) {
            throw e; // 抛出业务异常
        } catch (ExpiredJwtException e) {
            log.info("令牌已过期");
            throw new BusinessException("登录已过期，请重新登录");
        } catch (Exception ex) {
            log.info("令牌无效或格式错误");
            throw new BusinessException("无效的登录凭证");
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        BaseContext.removeCurrentId();
    }

}
