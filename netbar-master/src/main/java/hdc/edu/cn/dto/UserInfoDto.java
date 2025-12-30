package hdc.edu.cn.dto;
import hdc.edu.cn.domain.entity.SysUser;
import lombok.Data;

@Data
public class UserInfoDto extends SysUser {
    private String idCardName;
    private String idCardNumber;
}
