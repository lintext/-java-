package com.sm2.mapper;


import com.sm2.pojo.Users;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UsersMapper {
 List<Users> getAllUsers();

}
