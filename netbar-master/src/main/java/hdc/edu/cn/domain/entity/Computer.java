package hdc.edu.cn.domain.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.io.Serializable;

@Data
public class Computer implements Serializable {
    private static final long serialVersionUID = 1L;
    @TableId
    private Long computerId;
    private int usageFlag;
    private String notes;
}
