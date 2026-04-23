import java.util.Random;

public class Taboeiro {

    private char[][] taboeiro;
    private int numeroBarcos;

    public Taboeiro(int dimension, int barcos) {
        taboeiro = new char[dimension][dimension];
        numeroBarcos = barcos;
        iniciarTaboeiro(barcos);
    }

    public int getNumeroBarcos() {
        return numeroBarcos;
    }

    // 🔹 tamaño del tablero
    public int getSize() {
        return taboeiro.length;
    }

    // 🔹 obtener celda
    public char getCelda(int x, int y) {
        return taboeiro[x][y];
    }

    // 🔹 modificar celda
    public void setCelda(int x, int y, char valor) {
        taboeiro[x][y] = valor;
    }

    private void iniciarTaboeiro(int numBarcos) {
        Random rand = new Random();

        // rellenar con agua
        for (int i = 0; i < taboeiro.length; i++) {
            for (int j = 0; j < taboeiro[0].length; j++) {
                taboeiro[i][j] = '~';
            }
        }

        // colocar barcos
        for (int i = 0; i < numBarcos; i++) {
            while (true) {
                int x = rand.nextInt(taboeiro.length);
                int y = rand.nextInt(taboeiro.length);

                if (taboeiro[x][y] != 'B') {
                    taboeiro[x][y] = 'B';
                    break;
                }
            }
        }
    }

    // 🔹 línea del tablero
    public void mostrarLinea(int dimension) {
        for (int i = 0; i < dimension; i++) {
            System.out.print("+---");
        }
        System.out.println("+");
    }

    // 🔹 mostrar tablero
    public void mostrarTaboeiro() {
        mostrarLinea(taboeiro[0].length);

        for (int i = 0; i < taboeiro.length; i++) {
            for (int j = 0; j < taboeiro[0].length; j++) {
                System.out.print("| " + taboeiro[i][j] + " ");
            }
            System.out.println("|");
        }

        mostrarLinea(taboeiro[0].length);
    }

    // 🔹 test rápido
    public static void main(String[] args) {
        Taboeiro t1 = new Taboeiro(10, 4);
        t1.mostrarTaboeiro();
    }
}
