package com.github.emilienkia.localdevenv.mcp.tool;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Spring AI tool provider exposing {@link EnvironmentService} operations as MCP tools.
 *
 * <p>Spring AI's MCP server auto-configuration discovers {@code @Tool}-annotated
 * methods in Spring beans and registers them automatically.
 */
@Component
public class EnvironmentTools {

    private final EnvironmentService environmentService;

    public EnvironmentTools(EnvironmentService environmentService) {
        this.environmentService = environmentService;
    }

    @Tool(description = "Returns information about the current local development environment, "
            + "including OS name, Java version, and environment variables.")
    public EnvironmentInfo getCurrentEnvironment() {
        return environmentService.getCurrent();
    }

    @Tool(description = "Lists all known local development environments. "
            + "Currently returns the current JVM environment only; "
            + "future versions will discover Docker, WSL, and remote environments.")
    public List<EnvironmentInfo> listAllEnvironments() {
        return environmentService.listAll();
    }
}

