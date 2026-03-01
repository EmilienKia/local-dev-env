package com.github.emilienkia.localdevenv.cli;

import com.github.emilienkia.localdevenv.cli.command.GetCommand;
import com.github.emilienkia.localdevenv.cli.command.ListCommand;
import com.github.emilienkia.localdevenv.cli.shell.InteractiveShell;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.HelpCommand;

/**
 * Entry point for the Local Dev Env CLI.
 *
 * <p>When invoked with sub-command arguments (e.g. {@code lde get} or {@code lde list})
 * the corresponding command is executed and the process exits.
 *
 * <p>When invoked with no arguments, an interactive JLine shell is started.
 */
@Command(
        name = "lde",
        description = "Local Dev Env – manage your local development environments",
        mixinStandardHelpOptions = true,
        version = "lde 1.0-SNAPSHOT",
        subcommands = {
                GetCommand.class,
                ListCommand.class,
                HelpCommand.class
        }
)
public class CliApplication implements Runnable {

    @Override
    public void run() {
        // No sub-command given → start the interactive shell
        CommandLine commandLine = buildCommandLine();
        new InteractiveShell(commandLine).run();
    }

    public static void main(String[] args) {
        CommandLine commandLine = buildCommandLine();

        if (args.length == 0) {
            // Interactive mode
            new InteractiveShell(commandLine).run();
        } else {
            // Batch / scripted mode
            int exitCode = commandLine.execute(args);
            System.exit(exitCode);
        }
    }

    private static CommandLine buildCommandLine() {
        return new CommandLine(new CliApplication())
                .setCaseInsensitiveEnumValuesAllowed(true);
    }
}

