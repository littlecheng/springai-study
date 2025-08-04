package com.nsy.springaistudy;

import cn.nsy.nj.EnableAutoConfigTest;
import com.nsy.springaistudy.service.UserServiceImpl;
import com.nsy.springaistudy.service.api.ExampleService;
import com.nsy.springaistudy.util.ExampleExecuteTemplate;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.sql.SQLException;

@SpringBootApplication
@EnableAutoConfigTest
public class SpringaiStudyApplication {

    public static void main(String[] args) throws SQLException {
        SpringApplication.run(SpringaiStudyApplication.class, args);
//        try (ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringaiStudyApplication.class, args);) {
//            ExampleService userService =  applicationContext.getBean(ExampleService.class);
//            ExampleExecuteTemplate.run(userService);
//        }
    }



//    @Bean
//    public CommandLineRunner runner(ChatClient.Builder builder) {
//        return args -> {
//            ChatClient chatClient = builder.build();
//            String response = chatClient.prompt("介绍三国徐庶人物").call().content();
//            System.out.println(response);
//
//        };
//    }


}
