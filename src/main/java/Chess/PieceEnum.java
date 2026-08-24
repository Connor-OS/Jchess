package Chess;

import java.util.Map;
import java.util.Set;

enum Piece {
    WHITE_PAWN,
    WHITE_ROOK,
    WHITE_KNIGHT,
    WHITE_BISHOP,
    WHITE_QUEEN,
    WHITE_KING,

    BLACK_PAWN,
    BLACK_ROOK,
    BLACK_KNIGHT,
    BLACK_BISHOP,
    BLACK_QUEEN,
    BLACK_KING;

    public static final Set<Piece> queensAndRooks = Set.of(WHITE_QUEEN, BLACK_QUEEN, WHITE_ROOK, BLACK_ROOK);
    public static final Set<Piece> queensAndBishops = Set.of(WHITE_QUEEN, BLACK_QUEEN, WHITE_BISHOP, BLACK_BISHOP);
    public static final Set<Piece> knights = Set.of(WHITE_KNIGHT, BLACK_KNIGHT);
    public static final Set<Piece> kings = Set.of(WHITE_KING, BLACK_KING);
    public static final Set<Piece> promotionTargets = Set.of(WHITE_QUEEN, BLACK_QUEEN, WHITE_ROOK, BLACK_ROOK, WHITE_BISHOP, BLACK_BISHOP, WHITE_KNIGHT, BLACK_KNIGHT);

    private static final Set<Piece> whitePieces = Set.of(WHITE_PAWN, WHITE_ROOK, WHITE_KNIGHT, WHITE_BISHOP, WHITE_QUEEN, WHITE_KING);
    public boolean colour() {
        return whitePieces.contains(this);
    }

    private static final Map<Piece, String> shortFormMap= Map.ofEntries(
            Map.entry(WHITE_PAWN, "P"),
            Map.entry(WHITE_ROOK, "R"),
            Map.entry(WHITE_KNIGHT, "N"),
            Map.entry(WHITE_BISHOP, "B"),
            Map.entry(WHITE_QUEEN, "Q"),
            Map.entry(WHITE_KING, "K"),
            Map.entry(BLACK_PAWN, "p"),
            Map.entry(BLACK_ROOK, "r"),
            Map.entry(BLACK_KNIGHT, "n"),
            Map.entry(BLACK_BISHOP, "b"),
            Map.entry(BLACK_QUEEN, "q"),
            Map.entry(BLACK_KING, "k")
    );
    public String shortForm() {
        return shortFormMap.get(this);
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