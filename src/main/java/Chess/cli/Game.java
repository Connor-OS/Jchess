package Chess.cli;

import Chess.core.Move;
import Chess.core.Piece;
import Chess.core.Position;
import Chess.core.PositionState;
import Chess.resolver.MoveResolver;

import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.util.List;

public class Game {

    // Array based representation of the board
    Position position;

    private final BufferedReader reader;

    public Game(BufferedReader reader, Position position) {
        this.reader = reader;
        this.position = position;
    }

    public void runGame() {
        while(position != null) {
            renderBoard();
            position = takeTurn();
        }
    }


    private void renderBoard() {
        IO.println("   a b c d e f g h");
        for (int i=0; i<64; i++) {
            if ((i)%8 == 0) IO.print((i/8)+1 + " ");
            if (position.board()[i]  instanceof Piece p )
                IO.print("|" + p.getSymbol());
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

        return applyMove(move);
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
            String input = reader.readLine();

            if( input == null) {
                throw new IOException("Error reading Input");
            }

            input = input.strip()
                    .toLowerCase();

            int index = legalMoveStrings.indexOf(input);

            if (index >= 0) {
                return legalMoves.get(index);
            }
            IO.println( "Illegal move, please try again");
        }
    }

    private Position applyMove(Move move) {
        var board = position.board();
        if (move.promotion() instanceof Piece piece) {
            board[move.fromSquare()] = piece; // apply promotion;
        }
        board[ move.toSquare()] = board[move.fromSquare()];
        board[ move.fromSquare()] = null;

        // Construct the new position based on updated board
        return new Position(
                board,
                !position.whiteToMove(),
                0b1111, // TODO: implement castling
                1, // TODO: implement enpassant
                0, // TODO implement 50 move rule
                position.moveNumber() + 1
        );
    }
}
