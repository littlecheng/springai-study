package com.nsy.springaistudy.controller;

import com.nsy.springaistudy.entity.my.MyUser;
import com.nsy.springaistudy.listener.MyEvent;
import com.nsy.springaistudy.service.my.MyUserService;
import com.nsy.springaistudy.util.JwtUtil;
import com.nsy.springaistudy.util.NeedToken;
import com.nsy.springaistudy.util.SkipToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Page;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/20 21:47
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private MyUserService userService;


    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private JwtUtil jwtUtil;

    @Value("${app.jwt.expiration}")
    private Long expiration;

    @Autowired
    private ApplicationContext applicationContext;


    @GetMapping("/getAllUsers")
    public List<MyUser> findAllUsers() {
        applicationContext.publishEvent(new MyEvent(new MyUser("demo1", "123456"), "findAllUsers"));

        if (redisTemplate.hasKey("users")){
            return (List<MyUser>) redisTemplate.opsForValue().get("users");
        } else{
            List<MyUser> users = userService.getAllUsers();
            redisTemplate.opsForValue().set("users", users);
            return users;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> findAllUsers(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        MyUser u = (MyUser) redisTemplate.opsForValue().get(id);
        if(u != null){
            response.put("status", "success");
            response.put("data", u);
            return ResponseEntity.ok(response);
        }
        Optional<MyUser> user  =  userService.findById(id);
        if(user.isPresent()){
            response.put("status", "success");
            response.put("data", user);
            redisTemplate.opsForValue().setIfAbsent(id, user.get());
            return ResponseEntity.ok(response);
        }else{
            response.put("status", "fail");
            return ResponseEntity.ok(response);
        }
    }

    @GetMapping("/findByEmail")
    public ResponseEntity<Map<String, Object>> getUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String email) {

        Page<MyUser> userPage = userService.findByEmail(email,page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("list", userPage.getContent());
        response.put("currentPage", userPage.getNumber()+1);
        response.put("totalItems", userPage.getTotalElements());
        response.put("totalPages", userPage.getTotalPages());

        return ResponseEntity.ok(response);
    }


    @GetMapping("/findByName")
    @NeedToken
    public ResponseEntity<Map<String, Object>> findByName(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String firstName) {

        Page<MyUser> userPage = userService.findByName(firstName,page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("list", userPage.getContent());
        response.put("currentPage", userPage.getNumber()+1);
        response.put("totalItems", userPage.getTotalElements());
        response.put("totalPages", userPage.getTotalPages());

        return ResponseEntity.ok(response);
    }


    @GetMapping("/findByExample")
    public ResponseEntity<Map<String, Object>> findByExample(
            // 默认页码为0
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String firstName) {
        Page<MyUser> userPage = userService.findByExample(firstName,page, size);
        Map<String, Object> response = new HashMap<>();
        response.put("list", userPage.getContent());
        response.put("currentPage", userPage.getNumber()+1);
        response.put("totalItems", userPage.getTotalElements());
        response.put("totalPages", userPage.getTotalPages());


//        List<User> userPage = userService.findByNativeQuery(firstName,page, size);
//        Long count = userService.countNativeQuery(firstName);
//        Map<String, Object> response = new HashMap<>();
//        response.put("list", userPage);
//        response.put("currentPage", page+1);
//        response.put("totalItems", count);
//        response.put("totalPages", count%size==0?count/size:count/size+1);


        return ResponseEntity.ok(response);
    }



    /**
     * 添加用户接口
     * 该接口用于添加一个新的用户到系统中
     *
     * @param user 用户对象，包含用户的详细信息
     * @return 返回一个包含操作状态的Map对象
     */
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>>  addUser(@RequestBody MyUser user) {
        userService.addUser(user);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        return ResponseEntity.ok(response);
    }


    //登录验证
    @PostMapping("/login")
    @SkipToken
    public ResponseEntity<Map<String, Object>>  login(@RequestParam String firstName,@RequestParam String password) {
        MyUser u = userService.verify(firstName,password);
        if(u == null){
            Map<String, Object> response = new HashMap<>();
            response.put("status", "login fail");
            return ResponseEntity.ok(response);
        }else{
            Map<String, Object> response = new HashMap<>();
            String token = jwtUtil.generateToken(u.getEmail());
            System.out.println("token = " + token);
            redisTemplate.opsForValue().set(u.getEmail(),token,expiration, TimeUnit.MINUTES);
            response.put("token", token);
            response.put("status", "success");
            return ResponseEntity.ok(response);
        }
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>>  delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        boolean deleted = userService.delete(id);
        response.put("status", deleted?"success":"fail");
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>>  update(@PathVariable Long id,@RequestParam String firstName,@RequestParam String lastName)  {
        Map<String, Object> response = new HashMap<>();
        if(userService.update(id,firstName,lastName)){
            response.put("status", "success");
        }else{
            response.put("status", "fail");
        }
        return ResponseEntity.ok(response);
    }



}
