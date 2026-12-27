package io.github.zeroparticles;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** The ON/OFF state and its file. Uses no Minecraft classes. */
public final class ParticleSettings {
    private static final String KEY = "enabled";

    private static volatile boolean enabled = true;
    private static Path file;

    private ParticleSettings() {
    }

    public static boolean isSuppressing() {
        return enabled;
    }

    /** A missing file means ON. */
    public static void load(Path path) throws IOException {
        file = path;
        enabled = true;
        if (!Files.exists(path)) {
            return;
        }
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(path)) {
            properties.load(reader);
        }
        enabled = !"false".equalsIgnoreCase(properties.getProperty(KEY, "true").trim());
    }

    /** Flips the state. It applies even if saving then fails. */
    public static boolean toggle() {
        enabled = !enabled;
        return enabled;
    }

    public static void save() throws IOException {
        if (file == null) {
            return;
        }
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        Properties properties = new Properties();
        properties.setProperty(KEY, Boolean.toString(enabled));
        try (Writer writer = Files.newBufferedWriter(file)) {
            properties.store(writer, "ZeroParticles");
        }
    }
}
