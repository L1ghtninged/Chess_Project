import java.util.HashMap;

/**
 * This class represents a structure for holding all
 */
public class SearchResult {
    private Move bestMove;
    private int bestEval = AI.negativeInfinity;

    /**
     * Thread-safe method, that updates the new best move
     * @param move Move that is possibly replacing the old
     * @param eval Score associated with the position after the move.
     */
    public synchronized void update(Move move, int eval) {
        if (eval > bestEval) {
            bestEval = eval;
            bestMove = move;

            if (eval > AI.positiveInfinity - 500) {
                AI.abortSearch.compareAndSet(false, true);
            }
        }
    }

    /**
     * Returns the optimal move, which was found in the scores hashmap
     * @return Best move that was found
     */
    public Move getBestMove() {
        return bestMove;
    }
}
