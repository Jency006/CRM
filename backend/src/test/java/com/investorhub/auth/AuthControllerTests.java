package com.investorhub.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.investorhub.user.Role;
import com.investorhub.user.RoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RoleRepository roleRepository;

    @BeforeEach
    void seedInvestorRole() {
        if (roleRepository.findByName("INVESTOR").isEmpty()) {
            roleRepository.save(new Role("INVESTOR", "Investor customer"));
        }
    }

    @Test
    void registrationReturnsAccessAndRefreshTokens() throws Exception {
        AuthDtos.RegisterRequest request = new AuthDtos.RegisterRequest(
            "investor@example.test",
            "StrongPassword123!",
            "Alex",
            "Investor"
        );

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.accessToken").isNotEmpty())
            .andExpect(jsonPath("$.refreshToken").isNotEmpty())
            .andExpect(jsonPath("$.tokenType").value("Bearer"));
    }

    @Test
    void protectedEndpointRejectsAnonymousRequest() throws Exception {
        mockMvc.perform(post("/api/leads")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"firstName":"Alex","lastName":"Lead","email":"lead@example.test","source":"WEBSITE","consentMarketing":true}
                    """))
            .andExpect(status().isForbidden());
    }
}
