package club.boyuan.official.teammatching.common;


import club.boyuan.official.teammatching.common.utils.JwtUtils;

public class JwtUtilsTest {

    public static void main(String[] args) {
        System.out.println("JWT_SERVER_SECRET=" + System.getenv("JWT_SERVER_SECRET"));
        String token = JwtUtils.generateServerToken("team_matching");
        System.out.println(token);
        System.out.println(
                JwtUtils.parseServerToken(token)
        );
    }
}
