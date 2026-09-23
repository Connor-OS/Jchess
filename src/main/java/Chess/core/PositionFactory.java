package Chess.core;

import static Chess.core.Piece.*;

public class PositionFactory {
    private PositionFactory() {}

    public static Position newGame() {
        return new Position(initialiseBoard(), true, 0, Position.NO_SQUARE, 0,1);
    }

    private static Piece[] initialiseBoard() {
//         a b c d e f g h
//      1 |R|N|B|Q|K|B|N|R|
//      2 |P|P|P|P|P|P|P|P|
//      3 | | | | | | | | |
//      4 | | | | | | | | |
//      5 | | | | | | | | |
//      6 | | | | | | | | |
//      7 |p|p|p|p|p|p|p|p|
//      8 |r|n|b|q|k|b|n|r|
        Piece[] board = new Piece[64];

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

        return board;
    }
}
