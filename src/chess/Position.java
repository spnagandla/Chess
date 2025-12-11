package chess;

public class Position {
    public int row, col;

    public Position(String notation){
        this.col = notation.charAt(0) - 'a';
        this.row = 8 - (notation.charAt(1) - '0');
    }

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
