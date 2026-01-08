package com.bdqn.service;

import com.bdqn.pojo.User;
import jakarta.validation.constraints.Pattern;

public interface UserService {
    User findUserByUserName(String username);

    void register(@Pattern(regexp = "^[a-zA-Z0-9_]{3,16}$", message = "用户名只能包含字母、数字和下划线，长度3-16位") String username, @Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{8,20}$",message="密码（8-20位，含大小写字母+数字）") String password);
}
