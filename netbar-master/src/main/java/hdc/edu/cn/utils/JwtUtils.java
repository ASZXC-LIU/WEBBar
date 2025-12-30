package hdc.edu.cn.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.util.DigestUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtils {
    private static final String KEY = "hdcCollege";

    /**
     * 接收业务数据，生成token并返回
     *
     * @return
     */
    public static String genToken(Map<String, Object> claims) {
        return JWT.create()
                .withClaim("claims", claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 2)) // 2小时后token过期
                .sign(Algorithm.HMAC256(KEY)); // 以 KEY 作为 token 的密钥
    }

    /**
     * 接收token，验证tonken,并返回业务数据
     *
     * @return
     */
    public static Map<String, Object> parseToken(String token) {
        return JWT.require(Algorithm.HMAC256(KEY))
                .build()
                .verify(token)
                .getClaim("claims")
                .asMap();
    }

    public static void main(String[] args) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 11);
        claims.put("name", "tom");
        System.out.println(DigestUtils.md5DigestAsHex("tom".getBytes()));
        System.out.println(genToken(claims));
        Map<String, Object> map = parseToken("eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJjbGFpbXMiOnsibmFtZSI6InRvbSIsImlkIjoxMX0sImV4cCI6MTczOTYzNjM3MX0.UjyF3wS16dJCehopxdmHjxeDcn2iRATHxiTPbsHwYQo");
        System.out.println(map.get("id") + "---" + map.get("name"));
    }
}
