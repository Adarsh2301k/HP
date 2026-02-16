import java.util.List;

public interface SuspiciousDetector {
    List<LogEntry> detect(List<LogEntry> logs);
}
