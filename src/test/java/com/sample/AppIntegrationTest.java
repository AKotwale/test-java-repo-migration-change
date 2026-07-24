package com.sample;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class AppIntegrationTest {

    @Test
    void shouldCreateObjectMapper() {

        App app = new App();

        assertNotNull(app.getMapper());

    }

}