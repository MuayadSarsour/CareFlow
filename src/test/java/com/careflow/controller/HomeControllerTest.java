package com.careflow.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HomeControllerTest {

    private final HomeController controller = new HomeController();

    @Test
    void homeShowsTheHomePage() {
        assertEquals("home", controller.home());
    }

    @Test
    void loginShowsTheLoginPage() {
        assertEquals("login", controller.login());
    }
}
