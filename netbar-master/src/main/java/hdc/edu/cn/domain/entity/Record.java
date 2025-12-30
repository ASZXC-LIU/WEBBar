package hdc.edu.cn.domain.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Record implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private Long userId;
    private Long computerId;
    private int fee;
    private LocalDateTime startTime;
    private LocalDateTime endTime;


}
