package com.sample;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

/**
 * Compatibility fixture: Commons IO 2.6 declares FileUtils.isSymlink(File)
 * with IOException. Commons IO 2.14 removes that checked exception, so this
 * catch block becomes a Java compilation error after the security upgrade.
 */
public class LegacyFileAdapter {

    public boolean isSymbolicLink(File file) {
        try {
            return FileUtils.isSymlink(file);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to inspect file", exception);
        }
    }
}
