import java.util.*;

public class LogManager {

    private List<LogEntry> allLogs = new ArrayList<>();
    private Map<String, List<LogEntry>> accountLogs = new HashMap<>();
    private Map<ActionType, List<LogEntry>> actionLogs = new HashMap<>();
    private Deque<LogEntry> recentLogs = new ArrayDeque<>();

    private int idCounter = 1;

    // Feature 1: Add Log
    public void addLog(String acc, ActionType type,
                       double amount, Status status) {

        LogEntry log = new LogEntry(idCounter++, acc, type, amount, status);

        allLogs.add(log);

        // account index
        accountLogs.putIfAbsent(acc, new ArrayList<>());
        accountLogs.get(acc).add(log);

        // action index
        actionLogs.putIfAbsent(type, new ArrayList<>());
        actionLogs.get(type).add(log);

        // recent logs
        recentLogs.addLast(log);
    }

    // Feature 2: Logs by Account (O(1))
    public List<LogEntry> getLogsByAccount(String acc) {
        return accountLogs.getOrDefault(acc, new ArrayList<>());
    }

    // Feature 3: Recent N Logs
    public List<LogEntry> getRecentLogs(int n) {

        List<LogEntry> result = new ArrayList<>();
        Iterator<LogEntry> itr = recentLogs.descendingIterator();

        while (itr.hasNext() && n-- > 0) {
            result.add(itr.next());
        }
        return result;
    }

    // Feature 5: Search by Action Type
    public List<LogEntry> searchByAction(ActionType type) {
        return actionLogs.getOrDefault(type, new ArrayList<>());
    }

    public List<LogEntry> getAllLogs() {
        return allLogs;
    }
}
