/**
 * This class represents one thread that searches the position after a specific move.
 */
public class MoveTask implements Runnable {

    private final ChessGame game;
    private final Move move;
    private final int depth;
    private final SearchResult result; // sdílený objekt na ukládání výsledků

    /**
     *
     * @param game Game that holds the current board
     * @param move The specific move
     * @param depth How many half-moves ahead to search
     * @param result Result structure to save the move and the evaluation into.
     */
    public MoveTask(ChessGame game, Move move, int depth, SearchResult result) {
        this.game = game;
        this.move = move;
        this.depth = depth;
        this.result = result;
    }


    @Override
    public void run() {

        if (AI.abortSearch.get()) return;

        Board board = game.board;
        Board tmp = new Board(board);
        tmp.makeMove(move);

        int numOfRepetitions = 0;
        for (Board b : game.boards) {
            if (b.equals(tmp)) numOfRepetitions++;
        }

        if (numOfRepetitions >= 3) {
            result.update(move, 0);
            return;
        }

        int evaluation = -AI.search(
                depth - 1,
                AI.negativeInfinity + 1,
                AI.positiveInfinity - 1,
                tmp
        );
        if (AI.abortSearch.get()) return;

        result.update(move, evaluation);
    }

}
