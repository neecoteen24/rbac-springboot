package com.example.experiment7;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class Experiment7BackendApplicationTests {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void publicEndpoint_isAccessibleWithoutAuth() throws Exception {
	mockMvc.perform(get("/api/public/hello"))
		.andExpect(status().isOk())
		.andExpect(content().contentTypeCompatibleWith(APPLICATION_JSON));
    }

    @Test
    void userEndpoint_withoutToken_returns401() throws Exception {
	mockMvc.perform(get("/api/user/profile"))
		.andExpect(status().isUnauthorized())
		.andExpect(content().string("{\"error\":\"unauthorized\"}"));
    }

    @Test
    void userToken_canAccessUserEndpoint_butGets403OnAdminEndpoint() throws Exception {
	String token = loginAndGetToken("user1", "user123");

	mockMvc.perform(get("/api/user/profile")
			.header("Authorization", "Bearer " + token))
		.andExpect(status().isOk());

	mockMvc.perform(get("/api/admin/dashboard")
			.header("Authorization", "Bearer " + token))
		.andExpect(status().isForbidden())
		.andExpect(content().string("{\"error\":\"forbidden\"}"));
    }

    @Test
    void adminToken_canAccessAdminEndpoint() throws Exception {
	String token = loginAndGetToken("admin1", "admin123");

	mockMvc.perform(get("/api/admin/dashboard")
			.header("Authorization", "Bearer " + token))
		.andExpect(status().isOk());
    }

    private String loginAndGetToken(String username, String password) throws Exception {
	String json = objectMapper.writeValueAsString(Map.of(
		"username", username,
		"password", password
	));

	String responseBody = mockMvc.perform(post("/api/auth/login")
			.contentType(APPLICATION_JSON)
			.content(json))
		.andExpect(status().isOk())
		.andReturn()
		.getResponse()
		.getContentAsString();

	JsonNode root = objectMapper.readTree(responseBody);
	assertThat(root.get("accessToken")).isNotNull();
	return root.get("accessToken").asText();
    }
}
