package com.nsy.springaistudy.entity.my;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/17 10:14
 */

@Entity
@Table(name = "t_my_user")
@Data
public class MyUser implements Serializable {

    private static final long serialVersionUID  = 2055978823496037261L;
    @Id
    @Column(name = "user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "password")
    private String password;

    @Column(unique = true)
    private String email;

    @Column(updatable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Date createdAt;

    @Column(updatable = false, insertable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Date updatedAt;

    public MyUser(String userName, String password){
        this.userName = userName;
        this.password = password;
    }

    public MyUser() {
    }
}
