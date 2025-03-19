/**
 * List of exceptions
 */

// Game ID related exceptions
public class GameIDExistsException extends Exception {
    public GameIDExistsException(String message) {
        super(message);
    }
}

// Match related exceptions
public class InvalidStateException extends Exception {
    public InvalidStateException(String message) {
        super(message);
    }
}

public class MatchNotFoundException extends Exception {
    public MatchNotFoundException(String message) {
        super(message);
    }
}

public class MatchNotPossibleException extends Exception {
    public MatchNotPossibleException(String message) {
        super(message);
    }
}

// Queue related exceptions
public class QueueOverflowException extends Exception {
    public QueueOverflowException(String message) {
        super(message);
    }
}

// Leaderboard related exceptions
public class LeaderboardExistsException extends Exception {
    public LeaderboardExistsException(String message) {
        super(message);
    }
}

// General exceptions
public class IndexOutOfBoundsException extends Exception {
    public IndexOutOfBoundsException(String message) {
        super(message);
    }
}

public class NullPointerException extends Exception {
    public NullPointerException(String message) {
        super(message);
    }
}