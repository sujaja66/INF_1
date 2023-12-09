package chess.Board;
public enum Color {
    BLACK {
        @Override
        public int direction() {
            return -1;
        }
    },
    WHITE {
        @Override
        public int direction() {
            return 1;
        }
    };

    public abstract int direction();
}
