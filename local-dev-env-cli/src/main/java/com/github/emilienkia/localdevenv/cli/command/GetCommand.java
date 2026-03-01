package com.github.emilienkia.localdevenv.cli.command;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.EnvironmentServiceImpl;
import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import picocli.CommandLine.Command;

import java.util.concurrent.Callable;

@Command(
        name = "get",
        description = "Display information about the current environment"
)
public class GetCommand implements Callable<Integer> {

    private final EnvironmentService service;

    public GetCommand() {
        this(new EnvironmentServiceImpl());
    }

    public GetCommand(EnvironmentService service) {
        this.service = service;
    }

    @Override
    public Integer call() {
        EnvironmentInfo info = service.getCurrent();
        System.out.println("Name    : " + info.name());
        System.out.println("Version : " + info.version());
        System.out.println("Variables (" + info.variables().size() + "):");
        info.variables().entrySet().stream()
                .sorted(java.util.Map.Entry.comparingByKey())
                .forEach(e -> System.out.printf("  %-30s = %s%n", e.getKey(), e.getValue()));
        return 0;
    }
}

