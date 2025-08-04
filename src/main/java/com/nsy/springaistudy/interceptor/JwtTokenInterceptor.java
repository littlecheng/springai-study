package com.nsy.springaistudy.interceptor;

import com.nsy.springaistudy.util.JwtUtil;
import com.nsy.springaistudy.util.NeedToken;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.lang.reflect.Method;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/22 13:42
 */
@Slf4j
@Component
public class JwtTokenInterceptor implements HandlerInterceptor {

    @Autowired
    private RedisTemplate<String,String> redisTemplate ;

    @Autowired
    private JwtUtil jwtUtil;

    public  boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object Method) throws Exception {
//        //1、从请求头中获取令牌
//        String token = getJwtFromRequest(request);
//        log.info("jwt校验:{}", token);
//        //判断当前拦截到的是Controller的方法还是其他资源
//        if (!(Method instanceof HandlerMethod)) {
//            //当前拦截到的不是动态方法，直接放行
//            return true;
//        }
//
//        HandlerMethod handlerMethod = (HandlerMethod) Method;
//        Method method = handlerMethod.getMethod();
//        if (method.isAnnotationPresent(NeedToken.class)) {
//            //校验令牌
//            if (StringUtils.hasText(token) ) {
//                if( !jwtUtil.validateToken(token)){
//                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid token");
//                    return false;
//                }
//                Claims claimsJws =  jwtUtil.parseJWT(token);
//                String email = claimsJws.getSubject();
//                String token_1 = redisTemplate.opsForValue().get(email);
//                if (token_1.equals(token)) {
//                    log.info("当前员工email：{}", email);
//                    //3、通过，放行
//                    return true;
//                }
//
//            }
//        }else{
//            return true;
//        }
//        return false;
        return true;
    }

    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

}
