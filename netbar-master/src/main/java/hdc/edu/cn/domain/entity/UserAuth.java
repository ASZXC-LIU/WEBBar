package hdc.edu.cn.domain.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserAuth implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private Long userId;
    private String idCardName;
    private String idCardNumber;
    private LocalDateTime verifiedAt;
}
