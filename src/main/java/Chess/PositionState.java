package Chess;

import java.util.List;

public record PositionState(List<Move> legalMoves, GameStatus status) {
}
