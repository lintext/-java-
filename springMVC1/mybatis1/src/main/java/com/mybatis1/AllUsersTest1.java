package com.mybatis1;

import com.mybatis1.mapper.UsersMapper;
import com.mybatis1.pojo.Users;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class AllUsersTest1 {

    public ArrayList<Users> getAllUsers() throws IOException {

        String resource = "mybatis-config.xml";
        
        InputStream inputStream = Resources.getResourceAsStream(resource);

        SqlSessionFactory sqlSessionFactory =
                new SqlSessionFactoryBuilder().build(inputStream);

        SqlSession session = sqlSessionFactory.openSession();

        UsersMapper usersMapper = session.getMapper(UsersMapper.class);

        ArrayList<Users> usersList =usersMapper.getAllUsers();

        System.out.println(usersList);

        return usersList;
    }
    public static void main(String[] args) throws IOException {

        new AllUsersTest1().getAllUsers();

    }
}
