package hdc.edu.cn.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import hdc.edu.cn.domain.entity.SysUser;
import hdc.edu.cn.dto.UserInfoDto;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<SysUser> {

    UserInfoDto UserInfoById(Long  id);
}
