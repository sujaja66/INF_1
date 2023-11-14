
class HelloWorld {
    public static void main(String[] args) {
        int poloha = 34;
        int figurka = 1;
        int x = poloha / 8;
        int y = poloha % 8;
        
            int[] dx = { 1, 1 };
            int[] dy = { 1, -1 };
            for (int i = 0; i < 2; i++) {
                for (int j = 1; j < 2; j++) {
                    int nextX = x + j * dx[i];
                    int nextY = y + j * dy[i];
                    if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                        int v = nextX * 8 + nextY;
                        if (v >= 0 && v < 64) {
                            if (v >= 0 && v < 64) {
                                System.out.println(nextX * 8 + nextY);
                                if (nextX * 8 + nextY == figurka) {
                                    j = 8;
                                }
                            }
                        }
                    }
                }

            
        }
    }
}