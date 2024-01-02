package chess.Piece;

public enum PieceType {

    PAWN {
        @Override
        public String toString() {
            return "Pawn";
        }
    },
    KNIGHT {
        @Override
        public String toString() {
            return "Knight";
        }
    },
    ROOK {
        @Override
        public String toString() {
            return "Rook";
        }
    },
    BISHOP {
        @Override
        public String toString() {
            return "Bishop";
        }
    },
    QUEEN {
        @Override
        public String toString() {
            return "Queen";
        }
    },
    KING {
        @Override
        public String toString() {
            return "King";
        }
    };

    private String name;

    private PieceType() {
        this.name = name();
    }

    public String toString() {
        return this.name;
    }
}
