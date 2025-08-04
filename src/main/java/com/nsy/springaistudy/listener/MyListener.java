package com.nsy.springaistudy.listener;

import com.nsy.springaistudy.entity.my.MyUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/24 20:07
 */
@Component
@Slf4j
public class MyListener implements ApplicationListener<MyEvent> {

    @Override
        public void onApplicationEvent(MyEvent event) {
                log.info("收到事件：" + event.getMessage());
                MyUser user  =  (MyUser)event.getSource();
                log.info("用户信息：" + user);
        }
}
