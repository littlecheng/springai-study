package com.nsy.springaistudy.controller;

import com.nsy.springaistudy.service.OrderServiceImpl;
import com.nsy.springaistudy.service.api.ExampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/8/1 21:00
 */
@RequestMapping("/order")
@RestController
public class OrderController {

    @Autowired
    private OrderServiceImpl orderService;

    @PostMapping("/buy")
    public ResponseEntity<Map<String, Object>> buy(@RequestParam int start,@RequestParam int end) throws SQLException {
        orderService.initEnvironment(start,end);
        orderService.processSuccess(start,end);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        return ResponseEntity.ok(response);
    }
}
