package com.nsy.springaistudy.util;

import io.jsonwebtoken.*;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Base64;
import java.util.Date;
import java.util.UUID;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/22 11:44
 */

@Component
@Slf4j
public class JwtUtil {

    // 令牌秘钥
    @Value("${app.jwt.secret}")
    private  String SECRET_KEY ;

    // 令牌有效期
    @Value("${app.jwt.expiration}")
    private  Long expiration ;

    /**
     * 随机码
     */
    public static String getUUID(){
        return UUID.randomUUID().toString().replaceAll("-","");
    }

    /**
     * 生成token
     * @param
     * @return
     */
    private  String getJwtBuilder(String subject) {
        return Jwts.builder()									//这里其实就是new一个JwtBuilder，设置jwt的body
                .setSubject(subject)							//sub(Subject)：代表这个JWT的主体，即它的所有人，是一个json字符串
                .setId(getUUID())								//设置jti(JWT ID)：是JWT的唯一标识，根据业务需要
                .signWith(SignatureAlgorithm.HS256,Base64.getEncoder().encode(SECRET_KEY.getBytes()))	//设置签名使用的签名算法和签名使用的秘钥
                .setIssuedAt(new Date())  //
                .setExpiration(getExpirationDate())				//设置过期时间
                .compressWith(CompressionCodecs.GZIP)			//用于在创建 JWT 时启用 Gzip 压缩。这可以帮助减小 JWT 字符串的大小，从而在传输过程中减少网络开销。
                .compact();
    }

    /**
     * 生成token的过期时间
     * @return
     */
    private  Date getExpirationDate(){
        return new Date(System.currentTimeMillis() + expiration);
    }

    /**
     * 解析
     * @param token
     * @return
     * @throws Exception
     */
    public  Claims parseJWT(String token) throws Exception {
        return Jwts.parserBuilder()
                .setSigningKey(Base64.getEncoder().encode(SECRET_KEY.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }



    /**
     * 获取当前token的用户信息
     * @param token
     * @return
     */
    public  String getEmailFromToken(String token){
        String email = "";
        try {
            Claims claims = parseJWT(token);
            email = claims.getSubject();
        }catch (Exception e){
            email = "";
        }
        return email;
    }

    /**
     * 根据用户信息生成token
     */
    public   String generateToken(String email) {
        return getJwtBuilder(email);
    }

    // 验证token
    public  boolean validateToken(String authToken) {
        try {
            Jwts.parserBuilder().setSigningKey(Base64.getEncoder().encode(SECRET_KEY.getBytes())).build().parseClaimsJws(authToken);
            return true;
        } catch (ExpiredJwtException ex) {
            log.info("token过期");
            return false;
        } catch(Exception e){
            log.info(e.getMessage());
            return false;
        }
    }


    public static void main(String[] args) {
//        String token = generateToken("littercheng");
//        System.out.println("token = "+token);
//
//       String email =  getEmailFromToken(token);
//        System.out.println("email = " + email);
//
//
//        validateToken(token);
    }


}
