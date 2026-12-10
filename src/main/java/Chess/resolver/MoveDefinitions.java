package Chess.resolver;

public class MoveDefinitions {
    public static int forward = 8;
    public static int forwardLeft = 7;
    public static int forwardRight = 9;
    public static int right = 1;

    public static int[] rookDirections = {forward, -forward, right, -right};
    public static int[] bishopDirections = {forwardLeft, -forwardLeft, forwardRight, -forwardRight};
    public static int[] queenDirections = {forward, -forward, right, -right,
            forwardLeft, -forwardLeft, forwardRight, -forwardRight};

    public static int[][] knightOffsets = {
            {2, 1},
            {2, -1},
            {-2, 1},
            {-2, -1},
            {1, 2},
            {1, -2},
            {-1, 2},
            {-1, -2}
    };

    public static int[][] kingOffsets = {
            {1, 1},
            {1, 0},
            {1, -1},
            {0, 1},
            {0, -1},
            {-1, 1},
            {-1, 0},
            {-1, -1}
    };
}
