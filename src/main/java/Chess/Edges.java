package Chess;

public class Edges {

    // Edge detection
    static public int file(int square) {
        return square % 8;
    }

    static public int rank(int square) {
        return square / 8;
    }

    static public boolean edgeDetect(int fromSquare, int toSquare) {
        if (isHorizontalEdge(toSquare)) {
            return true; // gone of the top or bottom of the board
        }

        if (Math.abs(file(toSquare) - file(fromSquare)) > 2 ) {
            return true; // move has wrapped around the board , 2 allows for knight moves
        }

        return false;
    }




    static public boolean isLeftEdge(int square) {
        //Simply checks if square is in H file, so can be used to check it has looped back from left to right edge, or if
        return file(square+1) == 0;
    }

    static public boolean isRightEdge(int square) {
        // Simply checks if square is in A file, so can be used to check it has looped back from right to left edge, or if
        return file(square) == 0;
    }

    static public boolean isLeftOrHorizontalEdge(int square) {
        //checks if square has looped back from left to right edge
        return isLeftEdge(square) || isHorizontalEdge(square);
    }

    static public boolean isRightOrHorizontalEdge(int square) {
        // Checks if square has looped back from right to left edge
        return isRightEdge(square) || isHorizontalEdge(square);
    }

    static public boolean isTopEdge(int square) {
        // Check if square is out of bounds
        return square > 63;
    }

    static public boolean isBottomEdge(int square) {
        // Check if square is out of bounds
        return square < 0;
    }

    static public boolean isHorizontalEdge(int square) {
        return isTopEdge(square) || isBottomEdge(square);
    }

    static public boolean isVerticalEdge(int square) {
        return isLeftEdge(square) ||
                isRightEdge(square);
    }

    static public boolean isEdge(int square) {
        return isHorizontalEdge(square) || isVerticalEdge(square);
    }
}
