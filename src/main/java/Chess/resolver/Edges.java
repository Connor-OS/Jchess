package Chess.resolver;

public class Edges {

    // Edge detection
    static public int file(int square) {
        return square % 8;
    }

    static public int rank(int square) {
        return square / 8;
    }

    static public boolean edgeDetect(int fromSquare, int toSquare) {
        //function returns true if move takes piece of the board

        if ( toSquare < 0 || toSquare > 63) {
            return true; // gone of the top or bottom of the board
        }

        if (Math.abs(file(toSquare) - file(fromSquare)) > 2 ) {
            return true; // move has wrapped around the board , 2 allows for knight moves
        }

        return false;
    }
}
