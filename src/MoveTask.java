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
        Board board = game.board;
        Board tmp = new Board(board);
        tmp.makeMove(move);
        int numOfRepetitions = 0;
        for(Board b: game.boards){
            if(b.equals(tmp)){
                numOfRepetitions++;
            }
        }
        int evaluation = 0;

        if(numOfRepetitions != 3){ // Repeating a position 3 times is a draw.
            evaluation = -AI.search(depth - 1, Integer.MIN_VALUE + 1, Integer.MAX_VALUE - 1, tmp);

        }
        result.add(move, evaluation);

    }
}
