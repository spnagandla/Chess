package chess;

public class Board {
    private Piece[][] grid = new Piece[8][8];

    public Board() { initialize(); }

    private void initialize(){
        for(int i = 0; i < 8; i++){
            grid[0][0] = new King(Color.WHITE);
        }
    }

    public Piece getPiece(Position pos){
        return grid[pos.row][pos.col];
    }


}
