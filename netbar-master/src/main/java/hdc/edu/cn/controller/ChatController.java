package hdc.edu.cn.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import hdc.edu.cn.common.AjaxResult;
import hdc.edu.cn.domain.entity.ChatMessage;
import hdc.edu.cn.mapper.ChatMessageMapper;
import hdc.edu.cn.service.impl.ChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    private ChatMessageService chatMessageService;

    @GetMapping("/history")
    public AjaxResult getChatHistory() {
        List<ChatMessage> list = chatMessageService.getAllMessages();
        return AjaxResult.success(list);
    }
}
