package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.common.HttpStatus;
import hdc.edu.cn.domain.entity.SysUser;
import hdc.edu.cn.domain.entity.UserAuth;
import hdc.edu.cn.domain.model.LoginBody;
import hdc.edu.cn.dto.UserInfoDto;
import hdc.edu.cn.service.SysUserService;
import hdc.edu.cn.service.UserAuthService;
import hdc.edu.cn.utils.JwtUtils;
import hdc.edu.cn.utils.StringUtils;
import hdc.edu.cn.utils.ThreadLocalUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController

public class UserController {
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private SysUserService userService;
    @Autowired
    private UserAuthService userAuthService;


    @PostMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody) {
        AjaxResult ajaxResult = AjaxResult.success();
        //从请求体中获取用户名和密码
        String username = loginBody.getUsername();
        String password = DigestUtils.md5DigestAsHex(loginBody.getPassword().getBytes());
        //这里注意的是，前端传来的数据是明文的，所以我们要加密用md5的方式加密并且和数据库中的密码进行比对
        System.out.println(password);

        //通过用户名查询用户
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysUser::getUsername, username);
        SysUser user = userService.getOne(queryWrapper);
        // 根据user的值返回对应的结果
//        AjaxResult ajaxResult; //初始化一个AjaxResult对象
        if (StringUtils.isNull(user)) {//用户不存在
            ajaxResult = AjaxResult.error("用户名错误");
        } else if (!password.equals(user.getPassword())) {
            ajaxResult = AjaxResult.error("密码错误");
        } else {
            HashMap<String, Object> claims = new HashMap<>();//载荷，就是JWT中要保存的用户id和用户名
            claims.put("id", user.getId());
            claims.put("username", user.getUsername());
            String token = JwtUtils.genToken(claims);

            Object object = redisTemplate.opsForValue().get(token);
            if (object != null) {
                redisTemplate.delete(token);
            }
            //把token存储到redis中，并设置过期时间
            redisTemplate.opsForValue().set(token, token, 1, TimeUnit.HOURS);
            System.out.println(token);
// 登录成功后

            ajaxResult = AjaxResult.success("登录成功", token);
        }
        return ajaxResult;
    }

    @PostMapping("/register")
    public AjaxResult register(@RequestBody SysUser user) {
        AjaxResult ajaxResult;
        user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
        if (userService.save(user)) {
            ajaxResult = AjaxResult.success("注册成功");
        } else {
            ajaxResult = AjaxResult.error("注册失败");
        }
        return ajaxResult;
    }

    //登出
    @PostMapping("/logout")
    private AjaxResult logout(HttpServletRequest request) {
        String token = request.getHeader("Authorization");  //获取当前登录用户的token
        AjaxResult ajaxResult; //初始化一个AjaxResult对象
        Object object = redisTemplate.opsForValue().get(token);
        if (object != null) {
            redisTemplate.delete(token); //从redis中删除token
            ajaxResult = AjaxResult.success("用户退出");
        } else {
            ajaxResult = AjaxResult.error(HttpStatus.BAD_REQUEST, "退出失败");
        }
        return ajaxResult;
    }

    //获取用户信息
    @GetMapping("/userInfo")
    private AjaxResult getUserInfo() {
        AjaxResult ajaxResult; //初始化一个AjaxResult对象
        //根据用户名查询用户
        Map<String, Object> map = ThreadLocalUtils.get();
        SysUser user = userService.getById(Long.valueOf(map.get("id").toString()));

        ajaxResult = AjaxResult.success("用户名", user);
        return ajaxResult;
    }

    @PostMapping("/userInfoById")
    private AjaxResult getUserInfoById(@RequestBody SysUser user) {
        AjaxResult ajaxResult; //初始化一个AjaxResult对象
        //根据用户名查询用户

        UserInfoDto user1 = userService.UserInfoById(user.getId());
        ajaxResult = AjaxResult.success("用户名", user1);
        return ajaxResult;
    }

    //获取用户信息
    @PostMapping("/update")
    private AjaxResult updateUserInfo(@RequestBody SysUser user) {
        //根据用户名查询用户
        boolean flag =userService.updateById(user);
        if (flag){
            return AjaxResult.success("更新成功");
        }

        return AjaxResult.error("更新失败");
    }

    @PostMapping("/updateUserAuth")
    private AjaxResult updateUserAuth(@RequestBody UserAuth user) {
        //根据用户名查询用户
        boolean flag =userAuthService.save(user);
        if (flag){
            return AjaxResult.success("更新成功");
        }

        return AjaxResult.error("更新失败");
    }
}
