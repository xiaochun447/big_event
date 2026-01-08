package com.bdqn.mapper;

import com.bdqn.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select * from `user` where username = #{username}")
    User findUserByUserName(@Param("username")String username);
    @Insert("insert into `user` (id,username,password,create_time,update_time) values(null,#{username},#{password},now(),now()) ")
    void register(@Param("username")String username, @Param("password")String password);
}
