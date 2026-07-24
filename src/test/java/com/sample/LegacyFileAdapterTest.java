package com.sample;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.File;

import org.junit.jupiter.api.Test;

class LegacyFileAdapterTest {

    @Test
    void checksARegularFileUsingTheLegacyCommonsIoSignature() {
        File file = new File("example.txt");

        assertFalse(new LegacyFileAdapter().isSymbolicLink(file));
    }
}
