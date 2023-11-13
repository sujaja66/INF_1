
class HelloWorld {
    public static void main(String[] args) {
        int poloha = 18;
        int x = poloha / 8;
        int y = poloha % 8;
        int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
        int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };
        for (int i = 0; i < 8; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];
            if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                int v = nextX * 8 + nextY;
                if (v >= 0 && v < 64) {
                    System.out.println(nextX * 8 + nextY);
                }
            }

        }
    }
}