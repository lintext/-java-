package com.springPrj1;

import com.springPrj1.pojo.Users;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Tset1 {
    public static void main(String[] awrgs){
        System.out.println("114514");
    Users user = new Users();

    ClassPathXmlApplicationContext cpxac =
            new
        ClassPathXmlApplicationContext("classpath:spring1.xml");
    Users users1=(Users) cpxac.getBean("users1");
        Users users2=(Users) cpxac.getBean("users2");
    System.out.println(users1);
        System.out.println(users2);

    }
}
