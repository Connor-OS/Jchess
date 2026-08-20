package Chess;

import static Chess.Utils.squareToUci;

public record Move(int fromSquare, int toSquare) {

    public String toUci() {
        return squareToUci(fromSquare) + squareToUci(toSquare);
    }
}
