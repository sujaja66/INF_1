public class Kon extends Figurka {

    Kon(int poloha, Farba farba) {
        super(poloha, farba);
    }

    private static boolean isValidPosition(int x, int y) {
        return x >= 0 && x < 8 && y >= 0 && y < 8;
    }

    @Override
    public List<Tah> mozneTahy(Doska doska) {
        final List<Tah> moznyTah = new ArrayList<>();
        int x = this.poloha / 8;
        int y = this.poloha % 8;

        int[] dx = { 2, 1, -1, -2, -2, -1, 1, 2 };
        int[] dy = { 1, 2, 2, 1, -1, -2, -2, -1 };

        for (int i = 0; i < 8; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];

            if (isValidPosition(nextX, nextY)) {
                int konecnePolicko = nextX * 8 + nextY;
                Policko vyslednePolicko = doska.getPolicko(konecnePolicko);

                if (vyslednePolicko.volne()) {
                    moznyTah.add(new Tah());
                } else {
                    Figurka figurka = vyslednePolicko.getFigurka();
                    if (figurka.getFarba() != this.getFarba()) {
                        moznyTah.add(new Tah());
                    }
                }
            }
        }

        return moznyTah;
    }
}
