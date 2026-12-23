package com.careflow.controller;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.logout;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.careflow.entity.Role;
import com.careflow.entity.User;
import com.careflow.repository.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
class LoginFlowTest {

    private static final String EMAIL = "mona@example.com";
    private static final String PASSWORD = "secret-123";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @AfterEach
    void cleanUp() {
        userRepository.deleteAll();
    }

    private void createAccount(Role role) {
        userRepository.save(new User(EMAIL, passwordEncoder.encode(PASSWORD), role));
    }

    private ResultActions login(String email, String password) throws Exception {
        return mockMvc.perform(formLogin("/login").userParameter("email").user(email).password(password));
    }

    @ParameterizedTest
    @CsvSource({
        "PATIENT, /patient, Patient Home",
        "DOCTOR, /doctor, Doctor Home",
        "RECEPTIONIST, /receptionist, Reception Home",
        "ADMIN, /admin, Admin Home"
    })
    void loginTakesEachRoleToItsHomePage(Role role, String homePage, String heading) throws Exception {
        createAccount(role);

        MockHttpSession session = (MockHttpSession) login(EMAIL, PASSWORD)
                .andExpect(authenticated().withRoles(role.name()))
                .andExpect(redirectedUrl("/dashboard"))
                .andReturn().getRequest().getSession();

        mockMvc.perform(get("/dashboard").session(session)).andExpect(redirectedUrl(homePage));
        mockMvc.perform(get(homePage).session(session))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(heading)))
                .andExpect(content().string(containsString(EMAIL)));
    }

    @Test
    void loginIgnoresEmailLetterCase() throws Exception {
        createAccount(Role.PATIENT);

        login("Mona@Example.com", PASSWORD).andExpect(authenticated());
    }

    @Test
    void wrongPasswordIsRejected() throws Exception {
        createAccount(Role.PATIENT);

        login(EMAIL, "wrong-password")
                .andExpect(unauthenticated())
                .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    void unknownEmailIsRejectedTheSameWay() throws Exception {
        login("nobody@example.com", PASSWORD)
                .andExpect(unauthenticated())
                .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    void loginPageShowsTheErrorOnlyAfterAFailedLogin() throws Exception {
        mockMvc.perform(get("/login").param("error", ""))
                .andExpect(content().string(containsString("Incorrect email or password")));
        mockMvc.perform(get("/login"))
                .andExpect(content().string(not(containsString("Incorrect email or password"))));
    }

    @Test
    void logoutReturnsToTheLoginPage() throws Exception {
        mockMvc.perform(logout())
                .andExpect(unauthenticated())
                .andExpect(redirectedUrl("/login?logout"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"/doctor", "/receptionist", "/admin", "/doctors/add", "/doctors/edit/1"})
    void patientCannotOpenPagesOfOtherRoles(String page) throws Exception {
        mockMvc.perform(get(page).with(user(EMAIL).roles("PATIENT")))
                .andExpect(status().isForbidden())
                .andExpect(forwardedUrl("/access-denied"));
    }

    @Test
    void patientCannotAddADoctor() throws Exception {
        mockMvc.perform(post("/doctors/add").with(csrf()).with(user(EMAIL).roles("PATIENT")))
                .andExpect(status().isForbidden());
    }

    @Test
    void accessDeniedPageShowsTheMessage() throws Exception {
        mockMvc.perform(get("/access-denied"))
                .andExpect(status().isForbidden())
                .andExpect(content().string(containsString("You do not have permission")));
    }

    @Test
    void visitorIsSentToLogin() throws Exception {
        mockMvc.perform(get("/admin")).andExpect(redirectedUrl("/login"));
    }

    @Test
    void onlyAdminSeesTheAddDoctorButton() throws Exception {
        mockMvc.perform(get("/doctors").with(user(EMAIL).roles("ADMIN")))
                .andExpect(content().string(containsString("/doctors/add")));
        mockMvc.perform(get("/doctors").with(user(EMAIL).roles("PATIENT")))
                .andExpect(content().string(not(containsString("/doctors/add"))));
    }
}
