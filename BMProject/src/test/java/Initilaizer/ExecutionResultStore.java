package Initilaizer;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ExecutionResultStore {

    public static final List<String> PASSED = new CopyOnWriteArrayList<>();
    public static final List<String> FAILED = new CopyOnWriteArrayList<>();
    public static final List<String> SKIPPED = new CopyOnWriteArrayList<>();

    public static void clearAll() {
        PASSED.clear();
        FAILED.clear();
        SKIPPED.clear();
    }

    public static int passedCount() { return PASSED.size(); }
    public static int failedCount() { return FAILED.size(); }
    public static int skippedCount() { return SKIPPED.size(); }

    public static int totalCount() {
        return passedCount() + failedCount() + skippedCount();
    }
}
