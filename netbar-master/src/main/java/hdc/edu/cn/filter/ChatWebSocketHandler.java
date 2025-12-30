package hdc.edu.cn.filter;
// ✅ 新增的 fastjson 导入

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import hdc.edu.cn.domain.entity.ChatMessage;
import hdc.edu.cn.mapper.ChatMessageMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {
    @Autowired
    private ChatMessageMapper chatMessageMapper;
    // 所有用户会话（售后只有一个，其他用户多个）
    // 用于存储每个用户的连接（例如以 userId 区分）
    private static final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        Long userId = (Long) session.getAttributes().get("userId");
        System.out.println("WebSocket连接成功，userId=" + userId);
        sessions.put(String.valueOf(userId), session);
        System.out.println(userId + " connected");
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        JSONObject msg = JSON.parseObject(message.getPayload());
        String from = msg.getString("from");
        String content = msg.getString("content");

        // 💾 保存聊天记录
        ChatMessage chat = new ChatMessage();
        chat.setFromUser(Long.valueOf(from));
        chat.setContent(content);
        chat.setTimestamp(LocalDateTime.now());
        chatMessageMapper.insert(chat);

        // 📣 群发给所有在线用户
        for (WebSocketSession s : sessions.values()) {
            if (s.isOpen()) {
                s.sendMessage(new TextMessage(message.getPayload()));
            }
        }
    }


    private String getUserIdFromUri(WebSocketSession session) {
        // 假设连接地址：ws://host/ws/chat?userId=xxx
        String query = session.getUri().getQuery();
        return query.split("=")[1];
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.values().remove(session);
    }
}
