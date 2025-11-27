import java.util.HashMap;

/**
 * This class represents a structure for holding all
 */
public class SearchResult {
    private final HashMap<Move, Integer> scores = new HashMap<>();

    /**
     * Thread-safe method, that adds a new move to the scores hashmap
     * @param move Move that is added
     * @param score Score associated with the position after the move.
     */
    public synchronized void add(Move move, int score) {
        scores.put(move, score);
    }

    /**
     * Returns the optimal move, which was found in the scores hashmap
     * @return Best move that was found
     */
    public Move getBestMove() {
        Move bestMove = null;
        int bestEval = Integer.MIN_VALUE;

        for (var entry : scores.entrySet()) {
            int eval = entry.getValue();
            if (eval > bestEval) {
                bestEval = eval;
                bestMove = entry.getKey();
            }
        }
        return bestMove;
    }
}
