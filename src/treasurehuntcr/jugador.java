/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntcr;

/**
 *
 * @author Usuario
 */
public class jugador {

    private int codigo;
    private String alias;
    private int partidasJugadas;
    private int victorias;
    private int derrotas;
    private int mejorPuntaje;

    public jugador(int codigo, String alias) {
        this.codigo = codigo;
        this.alias = alias;
        this.partidasJugadas = 0;
        this.victorias = 0;
        this.derrotas = 0;
        this.mejorPuntaje = 0;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public int getVictorias() {
        return victorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public int getMejorPuntaje() {
        return mejorPuntaje;
    }

    public double getPorcentajeVictoria() {
        if (partidasJugadas == 0) {
            return 0.0;
        }
        return (victorias * 100.0) / partidasJugadas;
    }

    public void registrarResultadoPartida(boolean gano, int puntajeFinal) {
        partidasJugadas++;
        if (gano) {
            victorias++;
        } else {
            derrotas++;
        }
        if (puntajeFinal > mejorPuntaje) {
            mejorPuntaje = puntajeFinal;
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("===== ESTADÍSTICAS =====");
        System.out.println("Código: " + codigo);
        System.out.println("Jugador: " + alias);
        System.out.println("Partidas jugadas: " + partidasJugadas);
        System.out.println("Victorias: " + victorias);
        System.out.println("Derrotas: " + derrotas);
        System.out.printf("Porcentaje de victoria: %.1f%%%n", getPorcentajeVictoria());
        System.out.println("Mejor puntaje: " + mejorPuntaje);
    }
}
