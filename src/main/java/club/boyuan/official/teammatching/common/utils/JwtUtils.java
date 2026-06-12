package club.boyuan.official.teammatching.common.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * JWT工具类
 */
public class JwtUtils {
    
    /**
     * JWT密钥 - 使用HS512算法所需的安全密钥
     * 通过Keys.secretKeyFor(SignatureAlgorithm.HS512)生成，确保符合RFC 7518安全标准
     */
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS512);
    private static final String SERVER_SECRET =
            Objects.requireNonNull(
                    System.getenv("JWT_SERVER_SECRET"),
                    "环境变量 JWT_SERVER_SECRET 未配置"
            );
    private static final Key SERVER_SECRET_KEY =
            Keys.hmacShaKeyFor(
                    Decoders.BASE64.decode(SERVER_SECRET)
            );
    /**
     * JWT过期时间(毫秒) - 24小时
     */
    private static final long EXPIRATION_TIME = 24 * 60 * 60 * 1000;
    /**
     * 生成用户JWT令牌
     * @param userId 用户ID
     * @return JWT令牌
     */
    public static String generateToken(Integer userId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + EXPIRATION_TIME);
        
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(String.valueOf(userId))
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(SECRET_KEY)
                .compact();
    }

    /**
     * 生成服务器JWT令牌
     * @param clientId 服务器ID
     * @return JWT令牌
     */
    public static String generateServerToken(String clientId) {
        Date now = new Date();

        Map<String, Object> claims = new HashMap<>();
        claims.put("type", "server");
        claims.put("clientId", clientId);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(clientId)
                .setIssuedAt(now)
                .signWith(SERVER_SECRET_KEY)
                .compact();
    }
    
    /**
     * 解析JWT令牌
     * @param token JWT令牌
     * @return Claims对象
     */
    public static Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 解析服务器JWT令牌
     * @param token JWT令牌
     * @return Claims对象
     */
    public static Claims parseServerToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SERVER_SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
    /**
     * 验证JWT令牌是否有效
     * @param token JWT令牌
     * @return 是否有效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 从JWT令牌中获取用户ID
     * @param token JWT令牌
     * @return 用户ID
     */
    public static Integer getUserIdFromToken(String token) {
        Claims claims = parseToken(token);
        return Integer.valueOf(claims.getSubject());
    }
    
    /**
     * 获取JWT令牌过期时间(秒)
     * @return 过期时间(秒)
     */
    public static Long getExpirationTimeInSeconds() {
        return EXPIRATION_TIME / 1000;
    }
}