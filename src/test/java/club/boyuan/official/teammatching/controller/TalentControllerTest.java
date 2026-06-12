package club.boyuan.official.teammatching.controller;


import club.boyuan.official.teammatching.common.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class TalentControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void listTalentsForServer_shouldSuccess_whenServerTokenValid() throws Exception {
        String token = "请输入token";

        mockMvc.perform(get("/talent/server/list")
                        .header("Authorization", "Bearer " + token)
                        .param("skillTags", "Java")
                        .param("current", "1")
                        .param("size", "10"))
                .andDo(print())
                .andExpect(status().isOk());
    }
}
