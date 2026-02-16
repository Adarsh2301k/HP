import java.util.*;

public class FraudDetector implements SuspiciousDetector {

    @Override
    public List<LogEntry> detect(List<LogEntry> logs) {

        List<LogEntry> suspicious = new ArrayList<>();

        Map<String, Deque<LogEntry>> lastFiveLogs = new HashMap<>();

        for (LogEntry log : logs) {

            String acc = log.getAccountNumber();
            lastFiveLogs.putIfAbsent(acc, new ArrayDeque<>());

            Deque<LogEntry> dq = lastFiveLogs.get(acc);
            dq.addLast(log);

            if (dq.size() > 5)
                dq.removeFirst();

            // Rule 1: Withdrawal > 50000
            if (log.getActionType() == ActionType.WITHDRAW &&
                log.getAmount() > 50000) {

                suspicious.add(log);
            }

            // Rule 2: >3 failed logins in last 5 logs
            int failedCount = 0;
            for (LogEntry l : dq) {
                if (l.getActionType() == ActionType.FAILED_LOGIN)
                    failedCount++;
            }

            if (failedCount > 3) {
                suspicious.add(log);
            }
        }

        return suspicious;
    }
}
