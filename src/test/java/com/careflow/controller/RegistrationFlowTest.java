package com.careflow.controller;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.careflow.entity.User;
import com.careflow.repository.PatientRepository;
import com.careflow.repository.UserRepository;

// Sends the real form through the page, controller, service and database
@SpringBootTest
@AutoConfigureMockMvc
class RegistrationFlowTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @AfterEach
    void cleanUp() {
        patientRepository.deleteAll();
        userRepository.deleteAll();
    }

    private ResultActions submit(String nationalId, String email) throws Exception {
        return mockMvc.perform(post("/register").with(csrf())
                .param("name", "Ahmad Saleh")
                .param("nationalId", nationalId)
                .param("phone", "0599111111")
                .param("bloodType", "A+")
                .param("email", email)
                .param("password", "secret-123"));
    }

    @Test
    void registerPageOpensWithoutLogin() throws Exception {
        mockMvc.perform(get("/register"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Create Account")));
    }

    @Test
    void validFormCreatesTheAccountAndThePatient() throws Exception {
        submit("400000001", "ahmad@example.com")
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Patient registered successfully!")));

        User user = userRepository.findByEmail("ahmad@example.com").orElseThrow();
        assertTrue(passwordEncoder.matches("secret-123", user.getPassword()));
        assertEquals(user.getId(),
                patientRepository.findByNationalId("400000001").orElseThrow().getUser().getId());
    }

    @Test
    void repeatedEmailShowsTheMessageAndALinkToLogin() throws Exception {
        submit("400000001", "ahmad@example.com");

        submit("400000002", "Ahmad@Example.com")
                .andExpect(content().string(containsString("An account with this email already exists")))
                .andExpect(content().string(containsString("Go to login")));

        assertEquals(1, userRepository.count());
        assertEquals(1, patientRepository.count());
    }

    @Test
    void repeatedNationalIdDoesNotLeaveAnAccountBehind() throws Exception {
        submit("400000001", "ahmad@example.com");

        submit("400000001", "mona@example.com")
                .andExpect(content().string(containsString("This National ID is already registered.")));

        assertFalse(userRepository.existsByEmail("mona@example.com"));
    }
}
