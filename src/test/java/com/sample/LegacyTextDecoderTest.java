package com.sample;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class LegacyTextDecoderTest {

    @Test
    void encodesContentUsingTheLegacyCommonsIoMethod() throws Exception {
        assertArrayEquals(
            "secure upgrade".getBytes(StandardCharsets.UTF_8),
            new LegacyTextDecoder().encode("secure upgrade")
        );
    }
}
