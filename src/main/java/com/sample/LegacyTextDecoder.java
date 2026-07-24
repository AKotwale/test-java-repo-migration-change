package com.sample;

import java.io.IOException;

import org.apache.commons.io.IOUtils;

/**
 * Compatibility fixture: IOUtils.toByteArray(String) declares IOException in
 * Commons IO 2.6. Commons IO 2.14 removes that checked exception, so this
 * catch block becomes a Java compilation error after the security upgrade.
 */
public class LegacyTextDecoder {

    public byte[] encode(String content) {
        return IOUtils.toByteArray(content);
    }
}
