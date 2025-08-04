package com.nsy.springaistudy.service.my;

import com.nsy.springaistudy.entity.my.MyUser;
import com.nsy.springaistudy.repository.my.MyUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * @author littercheng
 * @Description TODO
 * @Date 2025/7/17 11:52
 */
@Service
public class MyUserService {
    @Autowired
    private MyUserRepository MyuserRepository;

    public List<MyUser> getAllUsers() {
        return MyuserRepository.findAll();
    }

    public MyUser addUser(MyUser user) {
        return MyuserRepository.save(user);
    }

    public Optional<MyUser> findById(Long id) {
        return  MyuserRepository.findById(id);
    }


    public Page<MyUser> findByEmail(String email,int page, int size) {
        // 创建分页请求
        PageRequest pageRequest = PageRequest.of(page-1, size);
        return MyuserRepository.findByEmail(email,pageRequest);
    }

    public Page<MyUser> findByName(String userName,int page, int size) {
        // 创建分页请求
        PageRequest pageRequest = PageRequest.of(page-1, size);
        return MyuserRepository.findByName(userName,pageRequest);
    }


    public Page<MyUser> findByExample(String userName,int pageNumber, int pageSize) {
        MyUser user = new MyUser();
        user.setUserName(userName);

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);
        //.withMatcher("userName",ExampleMatcher.GenericPropertyMatchers.contains());
        Example<MyUser> example = Example.of(user, matcher);

        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());
        return MyuserRepository.findAll(example, pageable);
    }

    public List<MyUser> findByNativeQuery(String userName, int page, int size) {
        int offset = page * size;
        return MyuserRepository.findByNativeQuery(userName,offset,size);
    }


    public Long countNativeQuery(String userName) {
        return MyuserRepository.count(userName);
    }

    public boolean delete(Long id ) {
         if(MyuserRepository.existsById(id)){
             MyuserRepository.deleteById(id);
             return true;
         }else{
             return false;
         }
    }


    public boolean update(Long id,String firstName,String password) {
        Optional<MyUser> user = MyuserRepository.findById(id);
        if(user.isPresent()){
            MyUser u =  user.get();
            u.setUserName(firstName);
            u.setPassword(password);
            MyuserRepository.save(u);
            return true;
        }else{
            return false;
        }

    }

    public MyUser verify(String userName, String password) {
        return MyuserRepository.existsByFirstNameAndPassword(userName,password);
    }
}
