package chess;

public class King extends Piece{
    public King(Color color) {
        super(color, PieceType.KING);
    }

    @Override
    public boolean isValidMove(Board board, Position from, Position to) { //(0, 0) -> (1, 1)
        int dx = Math.abs(from.row - to.row);
        int dy = Math.abs(from.col - to.col);

        if((dx <= 1 && dy <= 1) && (dx + dy != 0)){
            Piece dest = board.getPiece(to);
            return dest == null || dest.getColor() != this.color;
        }

        return false;
    }
}
