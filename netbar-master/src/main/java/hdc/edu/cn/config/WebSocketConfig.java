package hdc.edu.cn.config;

import hdc.edu.cn.filter.AuthHandshakeInterceptor;
import hdc.edu.cn.filter.ChatWebSocketHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
//这个类是实现了WebSocket（是一种网络通信协议）的功能，并且能够让用户能够实时消息。
@Configuration
@EnableWebSocket//开启 WebSocket 支持功能
public class WebSocketConfig implements WebSocketConfigurer {
    @Autowired
    private ChatWebSocketHandler chatHandler;
    //处理器！专门用来处理用户连接之后收到消息怎么办，发给谁，要不要保存到数据库里面？等等
    @Autowired
    private AuthHandshakeInterceptor authInterceptor;
    //拦截用的，看看用户是不是登录了，有没有权限什么的。

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(chatHandler, "/ws/chat")
                //注册一个 WebSocket 通道，地址是 /ws/chat，用户可以连到这个地址来进行聊天连接
                .setAllowedOrigins("*")//允许所有跨域连接（前后端分离项目必须加）
                .addInterceptors(authInterceptor);//连线之前，先让拦截器检查一下你有没有登录
    }
}
