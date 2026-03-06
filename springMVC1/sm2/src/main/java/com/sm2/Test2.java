package com.sm2;

import com.sm2.service.UserService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test2 {
    public static void main(String[] args){
        ClassPathXmlApplicationContext cpxac =
                new ClassPathXmlApplicationContext(
                        "classpath:spring.xml");
        UserService usersService=(UserService)
                cpxac.getBean("usersServiceImpl");
        System.out.println(usersService.getAllUsers());
    }
}
