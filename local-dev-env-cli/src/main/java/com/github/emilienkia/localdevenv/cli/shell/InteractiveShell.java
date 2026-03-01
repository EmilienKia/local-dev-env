package com.github.emilienkia.localdevenv.cli.shell;

import com.github.emilienkia.localdevenv.engine.EnvironmentService;
import org.jline.reader.EndOfFileException;
import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.UserInterruptException;
import org.jline.reader.impl.completer.StringsCompleter;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import picocli.CommandLine;

import java.io.IOException;

/**
 * Interactive shell built on top of JLine 3.
 * <p>
 * It provides readline editing, history and tab-completion for the known
 * sub-commands, then dispatches each input line through picocli.
 */
public class InteractiveShell {

    private static final String PROMPT = "lde> ";
    private static final String[] COMMANDS = {"get", "list", "help", "exit", "quit"};

    private final CommandLine commandLine;

    public InteractiveShell(CommandLine commandLine) {
        this.commandLine = commandLine;
    }

    public void run() {
        try (Terminal terminal = TerminalBuilder.builder()
                .system(true)
                .build()) {

            LineReader reader = LineReaderBuilder.builder()
                    .terminal(terminal)
                    .completer(new StringsCompleter(COMMANDS))
                    .variable(LineReader.HISTORY_FILE, System.getProperty("user.home") + "/.lde_history")
                    .build();

            terminal.writer().println("Local Dev Env interactive shell. Type 'help' or 'exit'.");
            terminal.writer().flush();

            while (true) {
                String line;
                try {
                    line = reader.readLine(PROMPT);
                } catch (UserInterruptException e) {
                    // Ctrl-C → continue
                    continue;
                } catch (EndOfFileException e) {
                    // Ctrl-D → exit
                    break;
                }

                if (line == null) {
                    break;
                }

                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                if ("exit".equalsIgnoreCase(line) || "quit".equalsIgnoreCase(line)) {
                    terminal.writer().println("Bye!");
                    terminal.writer().flush();
                    break;
                }

                // Dispatch through picocli
                String[] args = line.split("\\s+");
                commandLine.execute(args);
            }

        } catch (IOException e) {
            System.err.println("Shell error: " + e.getMessage());
        }
    }
}

