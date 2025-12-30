package hdc.edu.cn.service;

import com.baomidou.mybatisplus.extension.service.IService;
import hdc.edu.cn.domain.entity.SysUser;
import hdc.edu.cn.dto.UserInfoDto;

public interface SysUserService extends IService<SysUser> {
    UserInfoDto UserInfoById(Long  id);
}
