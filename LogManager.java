package Activity;
import java.util.*;

public class LogManager {

    private List<LogEntry> allLogs = new ArrayList<>();
    private Map<String, List<LogEntry>> accountMap = new HashMap<>();
    private Map<ActionType, List<LogEntry>> actionMap = new HashMap<>();
    private Deque<LogEntry> recentStack = new ArrayDeque<>();

    private SuspiciousDetector detector = new DefaultSuspiciousDetector();

    // Add Log
    public void addLog(LogEntry log) {
        allLogs.add(log);

        accountMap.computeIfAbsent(log.getAccountNumber(), k -> new ArrayList<>()).add(log);
        actionMap.computeIfAbsent(log.getActionType(), k -> new ArrayList<>()).add(log);

        recentStack.push(log);
    }

    // Get logs by account
    public List<LogEntry> getLogsByAccount(String acc) {
        return accountMap.getOrDefault(acc, Collections.emptyList());
    }

    // Recent N logs
    public List<LogEntry> getRecentLogs(int n) {
        List<LogEntry> result = new ArrayList<>();
        Iterator<LogEntry> it = recentStack.iterator();
        while (it.hasNext() && n-- > 0)
            result.add(it.next());
        return result;
    }

    // Search by action
    public List<LogEntry> searchByAction(ActionType type) {
        return actionMap.getOrDefault(type, Collections.emptyList());
    }

    // Suspicious logs
    public List<LogEntry> detectSuspicious() {
        return detector.detect(allLogs);
    }
}

