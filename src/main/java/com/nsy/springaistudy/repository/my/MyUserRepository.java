package com.nsy.springaistudy.repository.my;

import com.nsy.springaistudy.entity.my.MyUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/17 11:50
 */

@Repository
public interface MyUserRepository extends JpaRepository<MyUser, Long> {

    // 1.基础分页查询
    Page<MyUser> findByEmail(String email,Pageable pageable);

    // 方式2
    @Query("SELECT u FROM MyUser u WHERE u.userName = :userName")
    Page<MyUser> findByName(@Param("userName") String userName, Pageable pageable);


    @NativeQuery(value = "select u.* from t_my_user u  where u.user_name like %:userName% limit :offset,:size")
    List<MyUser> findByNativeQuery(String userName,int offset,int size);


    @NativeQuery(value = "select count(1) from t_my_user u  where u.user_name like %:user_name% ")
    Long count(String user_name);

    @Query("SELECT u FROM MyUser u WHERE u.userName = :userName AND u.password = :password")
    MyUser existsByFirstNameAndPassword(String userName, String password);
}
