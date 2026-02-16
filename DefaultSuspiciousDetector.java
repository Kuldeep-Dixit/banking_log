package Activity;
import java.util.*;

public class DefaultSuspiciousDetector implements SuspiciousDetector {

    @Override
    public List<LogEntry> detect(List<LogEntry> logs) {
        List<LogEntry> suspicious = new ArrayList<>();

        Map<String, Deque<LogEntry>> lastLogs = new HashMap<>();

        for (LogEntry log : logs) {

            lastLogs.putIfAbsent(log.getAccountNumber(), new ArrayDeque<>());
            Deque<LogEntry> dq = lastLogs.get(log.getAccountNumber());

            dq.addLast(log);
            if (dq.size() > 5)
                dq.removeFirst();

            // Condition 1: withdrawal > 50k
            if (log.getActionType() == ActionType.WITHDRAW && log.getAmount() > 50000)
                suspicious.add(log);

            // Condition 2: >3 failed login in last 5
            long failed = dq.stream()
                    .filter(l -> l.getActionType() == ActionType.FAILED_LOGIN)
                    .count();

            if (failed > 3)
                suspicious.add(log);
        }

        return suspicious;
    }
}
