package chess;

public class Queen extends Piece{
    public Queen(Color color, PieceType type) {
        super(color, PieceType.QUEEN);
    }

    @Override
    public boolean isValidMove(Board board, Position from, Position to) {
        int dx = to.row - from.row;
        int dy = to.col- from.col;

        int absDx = Math.abs(dx);
        int absDy = Math.abs(dy);

        boolean isDiagonal = absDx == absDy;
        boolean isStraight = (dx == 0 || dy == 0);

        if(!isDiagonal && !isStraight) return false;

        int stepX = Integer.compare(dx, 0);
        int stepY = Integer.compare(dy, 0);

        int x = from.row + stepX;
        int y = from.col + stepY;

        while(x != to.row || y != to.col){
            if(board.getPiece(new Position(x, y)) != null){
                return false;
            }
            x += stepX;
            y += stepY;
        }

        Piece dest = board.getPiece(to);
        return dest == null || dest.getColor() != this.color;

    }
}
