package com.bdqn.service.impl;

import com.bdqn.mapper.UserMapper;
import com.bdqn.pojo.User;
import com.bdqn.service.UserService;
import com.bdqn.utils.Md5Util;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.Pattern;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    //注入mapper
    @Resource
    public UserMapper userMapper;

    @Override
    public User findUserByUserName(String username) {
        return userMapper.findUserByUserName(username);
    }

    @Override
    public void register(String username, String password) {
    //密码加密
        userMapper.register(username, Md5Util.getMD5String(password));
    }
}
