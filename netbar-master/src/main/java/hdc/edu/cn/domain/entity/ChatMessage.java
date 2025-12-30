package hdc.edu.cn.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("chat_message")
public class ChatMessage {
    private static final long serialVersionUID = 1L;
    private Long id;
    private Long fromUser;
    private String content;
    private LocalDateTime timestamp;
}
