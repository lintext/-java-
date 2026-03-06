package com.sm2;

import com.sm2.pojo.Users;
import com.sm2.service.UserService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

public class Test1 {
    public static void main(String[] args){
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("spring.xml");
        UserService userService =(UserService) context.getBean("usersServiceImpl");
    List<Users> usersList=userService.getAllUsers();
    System.out.println(usersList);
    }
}
