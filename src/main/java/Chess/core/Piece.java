package Chess.core;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public enum Piece {
    WHITE_PAWN("P"), WHITE_ROOK("R"), WHITE_KNIGHT("N"),
    WHITE_BISHOP("B"), WHITE_QUEEN("Q"), WHITE_KING("K"),

    BLACK_PAWN("p"), BLACK_ROOK("r"), BLACK_KNIGHT("n"),
    BLACK_BISHOP("b"), BLACK_QUEEN("q"), BLACK_KING("k");

    private final String symbol;

    Piece(String symbol) { this.symbol = symbol; }

    public String getSymbol() { return symbol; }

    private static final Map<String, Piece> FROM_SYMBOL = new HashMap<>();
    static {
        for (Piece p : values()) {
            FROM_SYMBOL.put(p.symbol, p);
        }
    }

    public static Piece fromSymbol(String symbol) {
        return FROM_SYMBOL.get(symbol);
    }

    public static Piece fromSymbol(char symbol) {
        return FROM_SYMBOL.get(String.valueOf(symbol));
    }

    public static final Set<Piece> queensAndRooks = Set.of(WHITE_QUEEN, BLACK_QUEEN, WHITE_ROOK, BLACK_ROOK);
    public static final Set<Piece> queensAndBishops = Set.of(WHITE_QUEEN, BLACK_QUEEN, WHITE_BISHOP, BLACK_BISHOP);
    public static final Set<Piece> knights = Set.of(WHITE_KNIGHT, BLACK_KNIGHT);
    public static final Set<Piece> kings = Set.of(WHITE_KING, BLACK_KING);
    public static final Set<Piece> promotionTargets = Set.of(WHITE_QUEEN, BLACK_QUEEN, WHITE_ROOK, BLACK_ROOK, WHITE_BISHOP, BLACK_BISHOP, WHITE_KNIGHT, BLACK_KNIGHT);

    private static final Set<Piece> whitePieces = Set.of(WHITE_PAWN, WHITE_ROOK, WHITE_KNIGHT, WHITE_BISHOP, WHITE_QUEEN, WHITE_KING);
    public boolean colour() {
        return whitePieces.contains(this);
    }


    public boolean isPawn() {
        return this == WHITE_PAWN || this == BLACK_PAWN;
    }
    public boolean isRook() {
        return this == WHITE_ROOK || this == BLACK_ROOK;
    }
    public boolean isKnight() {
        return this == WHITE_KNIGHT || this == BLACK_ROOK;
    }
    public boolean isBishop() {
        return this == WHITE_BISHOP || this == BLACK_BISHOP;
    }
    public boolean isQueen() {
        return this == WHITE_QUEEN || this == BLACK_QUEEN;
    }
    public boolean isKing() {
        return this == WHITE_KING || this == BLACK_KING;
    }
}