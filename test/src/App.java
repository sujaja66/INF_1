public class App {
    public static void main(String[] args) throws Exception {
        getMovesrook(51, 44, false);
    }

    public static void getMoves(int position, int otherpiece, boolean otherpieceisenemy) {
        int finalPosition;
        int dy;
        int nextX;
        int nextY;
        final int dx = 0;
        final int direction = -1;
        int finalAttackSquare1;
        int finalAttackSquare2;
        final int x = position % 8;
        final int y = position / 8;
        if (y == 1 || y == 6) {
            dy = 2;
            nextY = y + dy * direction;
            if (nextY >= 0 && nextY < 8) {
                finalPosition = nextY * 8 + x;
                if (finalPosition >= 0 && finalPosition < 64) {
                    if (finalPosition != otherpiece) {
                        System.out.println(finalPosition);
                    }
                }
            }
        }
        dy = 1;
        nextY = y + dy * direction;
        if (nextY >= 0 && nextY < 8) {
            finalPosition = nextY * 8 + x;
            if (finalPosition >= 0 && finalPosition < 64) {
                if (finalPosition != otherpiece) {
                    System.out.println(finalPosition);
                }
                finalAttackSquare1 = finalPosition + 1;
                if (finalAttackSquare1 == otherpiece) {
                    if (otherpieceisenemy) {
                        System.out.println(finalAttackSquare1);

                    }
                }
                finalAttackSquare2 = finalPosition - 1;
                if (finalAttackSquare2 == otherpiece) {
                    if (otherpieceisenemy) {
                        System.out.println(finalAttackSquare2);

                    }
                }

            }
        }

    }

    public static void getMovesrook(int position, int otherpiece, boolean otherpieceisenemy) {
        int finalPosition;
        int x = position / 8;
        int y = position % 8;
        int[] dx = { 1, -1, 0, 0 };
        int[] dy = { 0, 0, -1, 1 };
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j < 8; j++) {
                int nextX = x + j * dx[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        if (finalPosition != otherpiece) {
                            System.out.println(finalPosition);
                        } else if (otherpieceisenemy) {
                            System.out.println(finalPosition);
                            j = 8;
                        } else {
                            j = 8;
                        }

                    }
                }
            }
        }

    }

    public static void getMovesqueen(int position, int otherpiece, boolean otherpieceisenemy) {
        int finalPosition;
        int x = position / 8;
        int y = position % 8;
        int[] dx = { 1, -1, 0, 0, 1, 1, -1, -1 };
        int[] dy = { 0, 0, 1, -1, 1, -1, -1, 1 };
        for (int i = 0; i < 8; i++) {
            for (int j = 1; j < 8; j++) {
                int nextX = x + j * dy[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        if (finalPosition != otherpiece) {
                            System.out.println(finalPosition);
                        } else if (otherpieceisenemy) {
                            System.out.println(finalPosition);
                            j = 8;
                        } else {
                            j = 8;
                        }

                    }
                }
            }
        }

    }

    public static void getMovesknight(int position, int otherpiece, boolean otherpieceisenemy) {
        int finalPosition;
        int x = position / 8;
        int y = position % 8;
        int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
        int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };
        for (int i = 1; i < 8; i++) {
            int nextX = x + dy[i];
            int nextY = y + dy[i];
            if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                finalPosition = nextX * 8 + nextY;
                if (finalPosition != otherpiece) {
                    System.out.println(finalPosition);
                } else if (otherpieceisenemy) {
                    System.out.println(finalPosition);
                    i = 8;
                } else {
                    i = 8;
                }

            }

        }

    }

    public static void getMovesbishop(int position, int otherpiece, boolean otherpieceisenemy) {
        int finalPosition;
        int x = position / 8;
        int y = position % 8;
        int[] dx = { 1, 1, -1, -1 };
        int[] dy = { 1, -1, -1, 1 };
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j < 8; j++) {
                int nextX = x + j * dy[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        if (finalPosition != otherpiece) {
                            System.out.println(finalPosition);
                        } else if (otherpieceisenemy) {
                            System.out.println(finalPosition);
                            j = 8;
                        } else {
                            j = 8;
                        }

                    }
                }
            }
        }

    }

    public static void getMovesking(int position, int otherpiece, boolean otherpieceisenemy) {
        int finalPosition;
        int x = position / 8;
        int y = position % 8;
        int[] dx = { 1, 1, 1, 0, 0, -1, -1, -1 };
        int[] dy = { 0, 1, -1, 1, -1, 0, 1, -1 };
        for (int i = 0; i < 8; i++) {
            for (int j = 1; j < 2; j++) {
                int nextX = x + j * dy[i];
                int nextY = y + j * dy[i];
                if (nextX >= 0 && nextX < 8 && nextY >= 0 && nextY < 8) {
                    int v = nextX * 8 + nextY;
                    if (v >= 0 && v < 64) {
                        finalPosition = nextX * 8 + nextY;
                        if (finalPosition != otherpiece) {
                            System.out.println(finalPosition);
                        } else if (otherpieceisenemy) {
                            System.out.println(finalPosition);
                            j = 2;
                        } else {
                            j = 2;
                        }

                    }
                }
            }
        }

    }
}
