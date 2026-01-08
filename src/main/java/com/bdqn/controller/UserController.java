package com.bdqn.controller;

import com.bdqn.pojo.Result;
import com.bdqn.pojo.User;
import com.bdqn.service.UserService;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.Pattern;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    //注入service
    @Resource
    private UserService userService;

    //1.注册
/*[访问修饰符] [返回类型] 方法名(参数列表) {
    // 方法体（具体执行的代码）
}
*/
    /*
    手机号（中国大陆）	^1[3-9]\d{9}$
    邮箱	^[\\w.-]+@[\\w-]+(\\.[\\w-]+)+$
    身份证号（简化）	^\\d{17}[\\dXx]$
    密码（8-20位，含大小写字母+数字）	^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[a-zA-Z\d@$!%*?&]{8,20}$
    */
    /*
          @Pattern(
            regexp = "^[a-zA-Z0-9_\\u4e00-\\u9fff]{3,16}$",
           message = "用户名长度为3-16位，可包含中文、英文字母、数字和下划线"
        )
        String username;
        ✅ 支持中文用户
        ✅ 兼容原有规则
        ✅ 避免特殊符号（如 @、空格、emoji）引发的安全或显示问题
        */
    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^[a-zA-Z0-9_\\u4e00-\\u9fff]{3,16}$", message = "用户名只能包含字母、数字和下划线，长度3-16位") String username,@Pattern(regexp="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{8,20}$",message="密码（8-20位，含大小写字母+数字）") String password){
        //校验-格式
        log.info("接收到用户名:{},密码:{}",username,password);

        //用户名唯一校验
       User user=userService.findUserByUserName(username);
        if(user != null){
            //用户名已被占用
            return Result.error("用户名已被占用！");
        }
      //3.可用-添加 （属性补全，在这块可以，放到后边也可以）
        userService.register(username,password);
        return Result.success();
    }





}
