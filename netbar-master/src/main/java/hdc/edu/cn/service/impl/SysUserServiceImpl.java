package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import hdc.edu.cn.domain.entity.SysUser;
import hdc.edu.cn.dto.UserInfoDto;
import hdc.edu.cn.mapper.UserMapper;
import hdc.edu.cn.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<UserMapper, SysUser> implements SysUserService {
    @Autowired
    private UserMapper UserMapper;
    @Override
    public UserInfoDto UserInfoById(Long  id){

    return UserMapper.UserInfoById(id);
    }
}
