package Chess.Piece;

public enum PieceType {

    PAWN {
        @Override
        public String toString() {
            return "Pawn";
        }

        @Override
        public String toStringMini() {
            return "P";
        }

    },
    KNIGHT {
        @Override
        public String toString() {
            return "Knight";
        }

        @Override
        public String toStringMini() {
            return "N";
        }

    },
    ROOK {
        @Override
        public String toString() {
            return "Rook";
        }

        @Override
        public String toStringMini() {
            return "R";
        }

    },
    BISHOP {
        @Override
        public String toString() {
            return "Bishop";
        }

        @Override
        public String toStringMini() {
            return "B";
        }

    },
    QUEEN {
        @Override
        public String toString() {
            return "Queen";
        }

        @Override
        public String toStringMini() {
            return "Q";
        }

    },
    KING {
        @Override
        public String toString() {
            return "King";
        }

        @Override
        public String toStringMini() {
            return "K";
        }
    };

    private String name;
    private String nameMini;

    private PieceType() {
        this.name = toString();
        this.nameMini = toStringMini();
    }

    public String toString() {
        return this.name;
    }

    public String toStringMini() {
        return this.nameMini;
    }
}
