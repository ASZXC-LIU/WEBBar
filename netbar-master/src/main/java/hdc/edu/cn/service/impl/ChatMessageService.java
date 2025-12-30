package hdc.edu.cn.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import hdc.edu.cn.domain.entity.ChatMessage;
import hdc.edu.cn.mapper.ChatMessageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ChatMessageService {
    @Autowired
    private ChatMessageMapper chatMessageMapper;
    public List<ChatMessage> getAllMessages() {
        QueryWrapper<ChatMessage> query = new QueryWrapper<>();
        query.orderByAsc("timestamp"); // 群聊按时间升序
        return chatMessageMapper.selectList(query);
    }
}
