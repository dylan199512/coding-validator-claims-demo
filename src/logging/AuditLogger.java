package logging;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class AuditLogger {

    private final String claimId;

    public AuditLogger(String claimId) {
        this.claimId = claimId;
    }

    private String prefix() {
        return "[" + LocalDateTime.now() + "] ";
    }

    public void info(String message) {
        write(prefix() + "INFO  - " + message);
    }

    public void warn(String message) {
        write(prefix() + "WARN  - " + message);
    }

    public void error(String message) {
        write(prefix() + "ERROR - " + message);
    }

    private void write(String line) {
        System.out.println(line); // console trace

        try (FileWriter fw = new FileWriter("logs/" + claimId + ".log", true)) {
            fw.write(line + "\n");
        } catch (IOException e) {
            System.err.println("Failed to write audit log: " + e.getMessage());
        }
    }
}
