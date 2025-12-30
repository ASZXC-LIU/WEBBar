package hdc.edu.cn.domain.model;

import lombok.Data;

/**
 * 用户登录对象
 */
@Data
public class LoginBody {
    private String username;
    private String password;
}
