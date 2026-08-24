package Chess;

import static Chess.Utils.squareToUci;

public record Move(int fromSquare, int toSquare, Piece promotion) {

    public String toUci() {
        return squareToUci(fromSquare) + squareToUci(toSquare) + (promotion == null ? "" : promotion.shortForm().toLowerCase());
    }
}
