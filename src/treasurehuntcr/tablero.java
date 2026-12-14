/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntcr;

import java.util.Random;

/**
 *
 * @author Usuario
 */
public class tablero {

    public static final int FILAS = 8;
    public static final int COLUMNAS = 8;
    public static final int TOTAL_TESOROS = 5;
    public static final int TOTAL_TRAMPAS = 5;
    public static final int TOTAL_OBSTACULOS = 10;

    public static final char VACIO = '.';
    public static final char OBSTACULO = '#';
    public static final char TESORO_OCULTO = 'T';
    public static final char TESORO_RECOGIDO = 'R';
    public static final char TRAMPA_OCULTA = 'X';
    public static final char TRAMPA_ACTIVADA = 'A';
    public static final char SALIDA = 'S';

    private final char[][] mapa = new char[FILAS][COLUMNAS];
    private final Random random = new Random();

    public tablero() {
        generarMapaNuevo();
    }

    public void generarMapaNuevo() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                mapa[f][c] = VACIO;
            }
        }
        mapa[FILAS - 1][COLUMNAS - 1] = SALIDA;

        colocarCantidadAleatoria(TESORO_OCULTO, TOTAL_TESOROS, false);
        colocarCantidadAleatoria(TRAMPA_OCULTA, TOTAL_TRAMPAS, false);
        colocarCantidadAleatoria(OBSTACULO, TOTAL_OBSTACULOS, true);
    }

    private void colocarCantidadAleatoria(char simbolo, int cantidad, boolean evitarFila0YCol7) {
        int colocados = 0;
        while (colocados < cantidad) {
            int f = random.nextInt(FILAS);
            int c = random.nextInt(COLUMNAS);

            boolean esInicio = (f == 0 && c == 0);
            boolean esSalida = (f == FILAS - 1 && c == COLUMNAS - 1);
            boolean violaObstaculo = evitarFila0YCol7 && (f == 0 || c == COLUMNAS - 1);

            if (!esInicio && !esSalida && !violaObstaculo && mapa[f][c] == VACIO) {
                mapa[f][c] = simbolo;
                colocados++;
            }
        }
    }

    public boolean dentroDeLimites(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    public char getCelda(int fila, int columna) {
        return mapa[fila][columna];
    }

    public void setCelda(int fila, int columna, char valor) {
        mapa[fila][columna] = valor;
    }

    public void imprimir(int filaJugador, int colJugador, boolean mostrarOcultos) {
        System.out.print("\n    ");
        for (int c = 0; c < COLUMNAS; c++) {
            System.out.print(" " + c + "  ");
        }
        System.out.println();

        for (int f = 0; f < FILAS; f++) {
            System.out.print(" " + f + "  ");
            for (int c = 0; c < COLUMNAS; c++) {
                char visual;
                if (f == filaJugador && c == colJugador) {
                    visual = 'P';
                } else {
                    char interno = mapa[f][c];
                    if (interno == OBSTACULO || interno == SALIDA) {
                        visual = interno;
                    } else if (interno == TESORO_OCULTO || interno == TRAMPA_OCULTA) {
                        visual = mostrarOcultos ? interno : VACIO;
                    } else {
                        visual = VACIO;
                    }
                }
                System.out.print("[" + visual + "] ");
            }
            System.out.println();
        }
        System.out.println("Leyenda: [P] Jugador | [#] Obstáculo | [S] Salida | [.] Espacio");
    }
}
