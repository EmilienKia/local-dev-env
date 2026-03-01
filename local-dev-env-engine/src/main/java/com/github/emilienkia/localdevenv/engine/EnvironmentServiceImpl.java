package com.github.emilienkia.localdevenv.engine;

import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;

import java.util.List;
import java.util.Map;

/**
 * Default implementation of {@link EnvironmentService} that reads the current
 * JVM / OS context from system properties and environment variables.
 */
public class EnvironmentServiceImpl implements EnvironmentService {

    @Override
    public EnvironmentInfo getCurrent() {
        String javaVersion = System.getProperty("java.version", "unknown");
        String osName = System.getProperty("os.name", "unknown");
        String name = osName + " / Java " + javaVersion;
        Map<String, String> variables = Map.copyOf(System.getenv());
        return new EnvironmentInfo(name, javaVersion, variables);
    }

    @Override
    public List<EnvironmentInfo> listAll() {
        // For now, we only expose the current environment.
        // Future implementations may discover additional environments
        // (Docker, WSL, remote machines, etc.)
        return List.of(getCurrent());
    }
}

