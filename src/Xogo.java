public class Xogo {

    private int intentosMaximos;
    private int disparos;
    private int puntos;
    private Taboeiro taboeiro;

    public Xogo(int dimensions, int numIntentos, int numBarcos) {
        taboeiro = new Taboeiro(dimensions, numBarcos);
        intentosMaximos = numIntentos;
        disparos = 0;
        puntos = 0;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getDisparos() {
        return disparos;
    }

    public int getIntentosMaximos() {
        return intentosMaximos;
    }

    public boolean hayIntentos() {
        return disparos < intentosMaximos;
    }

    public boolean disparo(int x, int y) {

        if (!hayIntentos()) {
            return false; // no quedan intentos
        }

        incrementarDisparo();

        // comprobar límites
        if (x < 0 || y < 0 || x >= taboeiro.getSize() || y >= taboeiro.getSize()) {
            return false;
        }

        // acierto
        if (taboeiro.getCelda(x, y) == 'B') {
            taboeiro.setCelda(x, y, 'X');
            puntos++;
            return true;
        }

        // fallo
        return false;
    }

    public boolean haGanado() {
        return puntos == taboeiro.getNumeroBarcos();
    }

    public void mostrarTaboeiro() {
        taboeiro.mostrarTaboeiro();
    }

    private void incrementarDisparo() {
        disparos++;
    }
}