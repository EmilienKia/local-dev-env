package com.github.emilienkia.localdevenv.cli.command;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import com.github.emilienkia.localdevenv.engine.EnvironmentServiceImpl;
import com.github.emilienkia.localdevenv.engine.model.EnvironmentInfo;
import picocli.CommandLine.Command;

import java.util.List;
import java.util.concurrent.Callable;

@Command(
        name = "list",
        description = "List all known environments"
)
public class ListCommand implements Callable<Integer> {

    private final EnvironmentService service;

    public ListCommand() {
        this(new EnvironmentServiceImpl());
    }

    public ListCommand(EnvironmentService service) {
        this.service = service;
    }

    @Override
    public Integer call() {
        List<EnvironmentInfo> all = service.listAll();
        if (all.isEmpty()) {
            System.out.println("No environments found.");
            return 0;
        }
        System.out.printf("%-40s  %s%n", "NAME", "VERSION");
        System.out.println("-".repeat(60));
        all.forEach(e -> System.out.printf("%-40s  %s%n", e.name(), e.version()));
        return 0;
    }
}

