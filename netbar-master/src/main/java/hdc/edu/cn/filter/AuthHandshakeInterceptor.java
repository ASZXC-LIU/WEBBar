package hdc.edu.cn.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import java.util.Map;

@Component
public class AuthHandshakeInterceptor implements HandshakeInterceptor {
    @Autowired
    private StringRedisTemplate redis;

    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response,
                                   WebSocketHandler handler, Map<String, Object> attributes) {
        String userIdStr = ((ServletServerHttpRequest) request).getServletRequest().getParameter("userId");

        System.out.println("WebSocket握手userId=" + userIdStr);
        if (userIdStr == null || userIdStr.isEmpty()) {
            System.out.println("userId为空，拒绝握手");
            return false;
        }

        attributes.put("userId", Long.valueOf(userIdStr));
        return true;
    }

    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response,
                               WebSocketHandler wsHandler, Exception exception) {
        // 可选：握手完成后的处理逻辑（可以为空）

    }

}

