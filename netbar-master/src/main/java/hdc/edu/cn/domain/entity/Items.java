package hdc.edu.cn.domain.entity;



import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;

import java.io.Serializable;
@Data
public class Items implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String name;
    private Long storageId;

    private Long typeId;
    private String description;
    private LocalDateTime lastUpdated;
    private LocalDateTime addedTime;
    @TableField("isDelete")
    private int isDelete;
}
