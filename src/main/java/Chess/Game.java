package Chess;

import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.util.List;

import static Chess.Piece.*;

public class Game {

    // Array based representation of the board
    Piece[] board = new Piece[64];
    Position position = new Position(board,true,0);

    private final BufferedReader reader;

    Game(BufferedReader reader) {
        this.reader = reader;

        initialiseBoard();
    }

    public void runGame() {
        while(position != null) {
            renderBoard();
            position = takeTurn();
        }
    }

    private void initialiseBoard() {
//         a b c d e f g h
//      1 |R|N|B|Q|K|B|N|R|
//      2 |P|P|P|P|P|P|P|P|
//      3 | | | | | | | | |
//      4 | | | | | | | | |
//      5 | | | | | | | | |
//      6 | | | | | | | | |
//      7 |p|p|p|p|p|p|p|p|
//      8 |r|n|b|q|k|b|n|r|

        for (int i=8; i<16; i++) {
            board[i] = WHITE_PAWN;
            board[i + 40] = BLACK_PAWN;
        }

        board[0] = board[7] = WHITE_ROOK;
        board[56] = board[63] = BLACK_ROOK;

        board[1] = board[6] = WHITE_KNIGHT;
        board[57] = board[62] = BLACK_KNIGHT;

        board[2] = board[5] = WHITE_BISHOP;
        board[58] = board[61] = BLACK_BISHOP;

        board[3] = WHITE_QUEEN;
        board[59] = BLACK_QUEEN;

        board[4] = WHITE_KING;
        board[60] = BLACK_KING;
    }

    private void renderBoard() {
        IO.println("   a b c d e f g h");
        for (int i=0; i<64; i++) {
            if ((i)%8 == 0) IO.print((i/8)+1 + " ");
            if (position.board()[i]  instanceof Piece p )
                IO.print("|" + p.shortForm());
            else {
                IO.print("| ");
            }
            if ((i+1)%8 == 0) IO.println("|"); //new row
        }
    }


    private Position takeTurn() {
        PositionState analysis = getPositionAnalysis();

        if (!displayGameStatus(analysis)) {
            return null; // Kind of crappy way to handle the game loop, could do with a better defined mechanism
        }

        Move move;
        try {
            move = promptForMove(analysis.legalMoves());
        } catch (IOException e) {
            IO.println("Error accepting user input");
            return null;
        }

        applyMove(move);

        return nextPosition();
    }

    private PositionState getPositionAnalysis() {
        return new MoveResolver(position).findLegalMoves();
    }

    private boolean displayGameStatus(PositionState analysis) {

        switch (analysis.status()) {
            case CHECKMATE ->
                    {
                        IO.println(
                            "Game Over Checkmate " +
                                    (position.isWhiteToMove() ? "Black" : "White") +
                                    " Wins");
                        return false;
                    }

            case STALEMATE ->
                    {
                        IO.println("Game Over Stalemate");
                        return false;
                    }

            default -> {return true;}
        }
    }

    private Move promptForMove(List<Move> legalMoves) throws IOException {
        Console console = System.console();

        List<String> legalMoveStrings = legalMoves.stream()
                .map(Move::toUci)
                .toList();


        IO.println("What's your move?\n" +
                legalMoveStrings.stream().sorted().toList());
        while (true) {
            String input = reader.readLine()
                    .strip()
                    .toLowerCase();

            int index = legalMoveStrings.indexOf(input);

            if (index >= 0) {
                return legalMoves.get(index);
            }
            IO.println( "Illegal move, please try again");
        }
    }

    private void applyMove(Move move) {
        board[ move.toSquare()] = board[move.fromSquare()];
        board[ move.fromSquare()] = null;
    }

    private Position nextPosition() {
        return new Position(
                board,
                !position.whiteToMove(),
                position.MoveNumber() + 1
        );
    }

}
