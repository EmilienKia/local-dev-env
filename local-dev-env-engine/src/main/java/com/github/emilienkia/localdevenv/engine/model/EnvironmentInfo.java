package com.github.emilienkia.localdevenv.engine.model;

import java.util.Map;

/**
 * Represents information about a local development environment.
 *
 * @param name      the name/identifier of the environment
 * @param version   the version of the runtime/platform
 * @param variables key/value pairs of environment variables
 */
public record EnvironmentInfo(
        String name,
        String version,
        Map<String, String> variables
) {}

