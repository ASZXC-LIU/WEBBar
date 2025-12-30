package hdc.edu.cn.filter;

import hdc.edu.cn.utils.JwtUtils;
import hdc.edu.cn.utils.ThreadLocalUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;

@Component
public class LoginFilter extends OncePerRequestFilter {
    @Autowired
    private RedisTemplate redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String path = request.getRequestURI();
        if (path.contains("login") || path.contains("common") || path.contains("/ws/chat") || path.contains("register")) {

            filterChain.doFilter(request, response);
            return;
        }

        try {
            String token = request.getHeader("Authorization");
            if (token == null){
                 token = request.getHeader("token");
            }
            if (token == null || token.isEmpty()) {
                throw new RuntimeException("Authorization header is missing");
            }
            Object object = redisTemplate.opsForValue().get(token);
            if (object == null) {
                throw new RuntimeException("Token is invalid or expired");
            }
            Map<String, Object> claims = JwtUtils.parseToken(token);
            ThreadLocalUtils.set(claims);
            filterChain.doFilter(request, response);
        } catch (RuntimeException e) {
            logger.warn("Authentication failed: {}", e);
            handleError(response, e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error in LoginFilter", e);
            handleError(response, "Internal server error");
        }
//        try{
//            String token = request.getHeader("Authorization");
//            Object object = redisTemplate.opsForValue().get(token);
//            if (object != null) {
//                Map<String, Object> claims = JwtUtils.parseToken(token);
//                //把业务数据存储到ThreadLocal中
//                ThreadLocalUtils.set(claims);
//                //放行
//                filterChain.doFilter(request, response);
//                return;
//            } else {
//                throw new RuntimeException("无效的Token"); //token已经失效了
//            }
//        }catch (RuntimeException e){
//            response.setStatus(401);  //http响应状态码为401
//            return; //不放行
//        } catch (Exception e) {
//            e.printStackTrace();
//            return;  //不放行
//        }
    }

    private void handleError(HttpServletResponse response, String errorMessage) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(
                "{\"code\": 401, \"message\": \"" + errorMessage + "\"}"
        );
    }
}
