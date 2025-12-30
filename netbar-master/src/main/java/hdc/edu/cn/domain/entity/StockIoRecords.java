package hdc.edu.cn.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("io_records")
public class StockIoRecords implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private Long itemId;
    private Long storageId;
    private int quantity;
    private int ioType;
    private LocalDateTime recordTime;
    private Long operatorId;
    private String note;

}
