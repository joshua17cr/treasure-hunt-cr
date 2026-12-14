/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntcr;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class juego {

    private static final int MAX_JUGADORES = 20;
    private static final int VIDAS_INICIALES = 3;

    private final Scanner scanner = new Scanner(System.in);
    private final jugador[] jugadores = new jugador[MAX_JUGADORES];
    private int cantidadJugadores = 0;
    private int siguienteCodigo = 1;

    public void ejecutar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarJugador();
                    break;
                case 2:
                    gestionarListadoJugadores();
                    break;
                case 3:
                    buscarJugadorPorAlias();
                    break;
                case 4:
                    iniciarFlujoPartida();
                    break;
                case 5:
                    mostrarMenuRanking();
                    break;
                case 6:
                    mostrarInstrucciones();
                    break;
                case 7:
                    mostrarAcercaDe();
                    break;
                case 8:
                    System.out.println("Saliendo de Treasure Hunt CR. ¡Pura vida!");
                    break;
                default:
                    System.out.println("Opción inválida. Ingrese un número entre 1 y 8.");
                    break;
            }
        } while (opcion != 8);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n========================================");
        System.out.println("           TREASURE HUNT CR");
        System.out.println("========================================");
        System.out.println("1. Registrar jugador");
        System.out.println("2. Listar jugadores");
        System.out.println("3. Buscar jugador");
        System.out.println("4. Iniciar partida");
        System.out.println("5. Ver ranking");
        System.out.println("6. Instrucciones del juego");
        System.out.println("7. Acerca de");
        System.out.println("8. Salir");
        System.out.println("========================================");
    }

    // ==================== JUGADORES Y BÚSQUEDA LINEAL ====================
    private void registrarJugador() {
        if (cantidadJugadores >= MAX_JUGADORES) {
            System.out.println("Capacidad máxima alcanzada (" + MAX_JUGADORES + " jugadores).");
            return;
        }

        String alias = leerAliasValido("Ingrese el alias del jugador: ", -1);
        if (alias == null) {
            return;
        }

        jugador nuevo = new jugador(siguienteCodigo++, alias);
        jugadores[cantidadJugadores] = nuevo;
        cantidadJugadores++;
        System.out.println("Jugador registrado con éxito. Código asignado: " + nuevo.getCodigo());
    }

    private void gestionarListadoJugadores() {
        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados todavía.");
            return;
        }

        listarJugadores();
        System.out.println("\n1. Modificar alias");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Ver estadísticas de un jugador");
        System.out.println("4. Volver al menú principal");

        int op = leerEntero("Seleccione una opción: ");
        switch (op) {
            case 1:
                modificarAliasJugador();
                break;
            case 2:
                eliminarJugador();
                break;
            case 3:
                verEstadisticasJugador();
                break;
            case 4:
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    private void listarJugadores() {
        System.out.println("\n--- JUGADORES REGISTRADOS (" + cantidadJugadores + "/" + MAX_JUGADORES + ") ---");
        for (int i = 0; i < cantidadJugadores; i++) {
            jugador j = jugadores[i];
            System.out.printf("%d. [Código: %d] Alias: %s | Partidas: %d | Victorias: %d | Mejor puntaje: %d%n",
                    (i + 1), j.getCodigo(), j.getAlias(), j.getPartidasJugadas(), j.getVictorias(), j.getMejorPuntaje());
        }
    }

    private void modificarAliasJugador() {
        String aliasActual = leerTextoNoVacio("Ingrese el alias actual del jugador: ");
        int indice = buscarIndiceLineal(aliasActual);
        if (indice == -1) {
            System.out.println("No existe un jugador con el alias '" + aliasActual + "'.");
            return;
        }

        String nuevoAlias = leerAliasValido("Ingrese el nuevo alias: ", indice);
        if (nuevoAlias != null) {
            jugadores[indice].setAlias(nuevoAlias);
            System.out.println("Alias actualizado correctamente a '" + nuevoAlias + "'.");
        }
    }

    private void eliminarJugador() {
        String alias = leerTextoNoVacio("Ingrese el alias del jugador a eliminar: ");
        int indice = buscarIndiceLineal(alias);
        if (indice == -1) {
            System.out.println("Jugador no encontrado.");
            return;
        }

        for (int i = indice; i < cantidadJugadores - 1; i++) {
            jugadores[i] = jugadores[i + 1];
        }
        jugadores[cantidadJugadores - 1] = null;
        cantidadJugadores--;
        System.out.println("Jugador '" + alias + "' eliminado correctamente.");
    }

    private void verEstadisticasJugador() {
        String alias = leerTextoNoVacio("Ingrese el alias del jugador: ");
        int indice = buscarIndiceLineal(alias);
        if (indice == -1) {
            System.out.println("No se encontró el jugador con alias '" + alias + "'.");
            return;
        }
        jugadores[indice].mostrarEstadisticas();
    }

    private void buscarJugadorPorAlias() {
        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados para buscar.");
            return;
        }

        String aliasBuscado = leerTextoNoVacio("Ingrese el alias a buscar: ");
        int indice = buscarIndiceLineal(aliasBuscado);
        if (indice != -1) {
            System.out.println("Jugador encontrado:");
            jugadores[indice].mostrarEstadisticas();
        } else {
            System.out.println("No se encontró ningún jugador con el alias '" + aliasBuscado + "'.");
        }
    }

    private int buscarIndiceLineal(String aliasBuscado) {
        for (int i = 0; i < cantidadJugadores; i++) {
            if (jugadores[i] != null && jugadores[i].getAlias().equalsIgnoreCase(aliasBuscado)) {
                return i;
            }
        }
        return -1;
    }

    private String leerAliasValido(String mensaje, int indiceExcluir) {
        String alias = leerTextoNoVacio(mensaje);
        for (int i = 0; i < cantidadJugadores; i++) {
            if (i != indiceExcluir && jugadores[i] != null
                    && jugadores[i].getAlias().equalsIgnoreCase(alias)) {
                System.out.println("Ya existe un jugador registrado con ese alias (sin importar mayúsculas/minúsculas).");
                return null;
            }
        }
        return alias;
    }

   /* // ==================== RANKING BURBUJA ====================
    private void mostrarMenuRanking() {
        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados para mostrar el ranking.");
            return;
        }

        boolean hayPartidas = false;
        for (int i = 0; i < cantidadJugadores; i++) {
            if (jugadores[i].getPartidasJugadas() > 0) {
                hayPartidas = true;
                break;
            }
        }
        if (!hayPartidas) {
            System.out.println("Aún no existen partidas completadas. Todos los puntajes están en 0.");
        }

        int criterio;
        do {
            System.out.println("\n--- RANKING ---");
            System.out.println("1. Mejor puntaje");
            System.out.println("2. Mayor cantidad de victorias");
            System.out.println("3. Mayor cantidad de partidas jugadas");
            System.out.println("4. Volver");
            criterio = leerEntero("Seleccione un criterio: ");

            if (criterio >= 1 && criterio <= 3) {
                imprimirRankingOrdenado(criterio, false);
            } else if (criterio != 4) {
                System.out.println("Opción inválida.");
            }
        } while (criterio != 4);
    }

    private void imprimirRankingOrdenado(int criterio, boolean ascendente) {
        jugador[] copia = new jugador[cantidadJugadores];
        for (int i = 0; i < cantidadJugadores; i++) {
            copia[i] = jugadores[i];
        }

        for (int i = 0; i < copia.length - 1; i++) {
            for (int j = 0; j < copia.length - 1 - i; j++) {
                int valA = obtenerValorCriterio(copia[j], criterio);
                int valB = obtenerValorCriterio(copia[j + 1], criterio);

                boolean debeIntercambiar = ascendente ? (valA > valB) : (valA < valB);
                if (debeIntercambiar) {
                    jugador temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        System.out.println("\n=== TABLA DE RANKING ===");
        for (int i = 0; i < copia.length; i++) {
            jugador j = copia[i];
            System.out.printf("%d. %s | Mejor puntaje: %d | Victorias: %d | Partidas: %d%n",
                    (i + 1), j.getAlias(), j.getMejorPuntaje(), j.getVictorias(), j.getPartidasJugadas());
        }
    }

    private int obtenerValorCriterio(jugador jugador, int criterio) {
        switch (criterio) {
            case 1:
                return jugador.getMejorPuntaje();
            case 2:
                return jugador.getVictorias();
            case 3:
                return jugador.getPartidasJugadas();
            default:
                return jugador.getMejorPuntaje();
        }
    }
*/
  /*  // ==================== PARTIDA ====================
    private void iniciarFlujoPartida() {
        if (cantidadJugadores == 0) {
            System.out.println("Debe registrar al menos un jugador antes de iniciar una partida.");
            return;
        }

        jugador jugadorActual = seleccionarJugador();
        if (jugadorActual == null) {
            return;
        }

        int accionPostPartida;
        do {
            jugarPartida(jugadorActual);
            System.out.println("\n¿Qué desea hacer?");
            System.out.println("1. Jugar nuevamente con " + jugadorActual.getAlias());
            System.out.println("2. Seleccionar otro jugador");
            System.out.println("3. Volver al menú principal");
            accionPostPartida = leerEntero("Seleccione una opción: ");

            if (accionPostPartida == 2) {
                jugador otro = seleccionarJugador();
                if (otro != null) {
                    jugadorActual = otro;
                    accionPostPartida = 1;
                }
            }
        } while (accionPostPartida == 1);
    }

    private jugador seleccionarJugador() {
        listarJugadores();
        int codigo = leerEntero("Ingrese el código del jugador para jugar: ");
        for (int i = 0; i < cantidadJugadores; i++) {
            if (jugadores[i].getCodigo() == codigo) {
                return jugadores[i];
            }
        }
        System.out.println("Código de jugador no válido.");
        return null;
    }

    private void jugarPartida(jugador jugador) {
        tablero tablero = new tablero();
        int fila = 0;
        int columna = 0;
        int vidas = VIDAS_INICIALES;
        int tesorosEncontrados = 0;
        int trampasActivadas = 0;
        int movimientosValidos = 0;
        boolean revelandoMapa = false;
        boolean gano = false;
        boolean perdioPorVidas = false;
        boolean abandono = false;

        System.out.println("\n¡Comienza la partida para " + jugador.getAlias() + "! Meta: recoger "
                + tablero.TOTAL_TESOROS + " tesoros y llegar a [7][7].");

        while (!gano && !perdioPorVidas && !abandono) {
            tablero.imprimir(fila, columna, revelandoMapa);
            System.out.println("Jugador: " + jugador.getAlias()
                    + " | Posición: [" + fila + "][" + columna + "]"
                    + " | Vidas: " + vidas
                    + " | Tesoros: " + tesorosEncontrados + "/" + tablero.TOTAL_TESOROS
                    + " | Movimientos válidos: " + movimientosValidos);
            System.out.println("Controles: [W] Arriba | [S] Abajo | [A] Izquierda | [D] Derecha | [M] Mostrar/Ocultar ocultos | [Q] Abandonar");
            System.out.print("Movimiento: ");

            String entrada = scanner.nextLine().trim().toUpperCase();
            if (entrada.isEmpty()) {
                System.out.println("Movimiento inválido o fuera del tablero.");
                continue;
            }

            char comando = entrada.charAt(0);
            if (comando == 'M') {
                revelandoMapa = !revelandoMapa;
                continue;
            }

            if (comando == 'Q') {
                System.out.println("¿Está seguro de abandonar la partida?");
                System.out.println("1. Sí");
                System.out.println("2. No");
                if (leerEntero("Seleccione una opción: ") == 1) {
                    abandono = true;
                }
                continue;
            }

            int nuevaFila = fila;
            int nuevaCol = columna;
            switch (comando) {
                case 'W':
                    nuevaFila--;
                    break;
                case 'S':
                    nuevaFila++;
                    break;
                case 'A':
                    nuevaCol--;
                    break;
                case 'D':
                    nuevaCol++;
                    break;
                default:
                    System.out.println("Movimiento inválido o fuera del tablero.");
                    continue;
            }

            if (!tablero.dentroDeLimites(nuevaFila, nuevaCol)) {
                System.out.println("Movimiento inválido o fuera del tablero.");
                continue;
            }

            if (tablero.getCelda(nuevaFila, nuevaCol) == tablero.OBSTACULO) {
                System.out.println("Celda bloqueada por un obstáculo.");
                continue;
            }

            fila = nuevaFila;
            columna = nuevaCol;
            movimientosValidos++;

            char celda = tablero.getCelda(fila, columna);
            if (celda == tablero.TESORO_OCULTO) {
                tesorosEncontrados++;
                tablero.setCelda(fila, columna, tablero.TESORO_RECOGIDO);
                System.out.println("¡Tesoro encontrado! (" + tesorosEncontrados + "/" + tablero.TOTAL_TESOROS + ")");
            } else if (celda == tablero.TRAMPA_OCULTA) {
                vidas--;
                trampasActivadas++;
                tablero.setCelda(fila, columna, tablero.TRAMPA_ACTIVADA);
                System.out.println("¡Trampa activada y vidas restantes: " + vidas + "!");
                if (vidas <= 0) {
                    vidas = 0;
                    perdioPorVidas = true;
                    System.out.println("Derrota: te has quedado sin vidas.");
                }
            } else if (celda == tablero.SALIDA) {
                if (tesorosEncontrados >= tablero.TOTAL_TESOROS) {
                    gano = true;
                    System.out.println("¡Felicidades! Has llegado a la salida con todos los tesoros.");
                } else {
                    System.out.println("Salida encontrada sin haber reunido todos los tesoros ("
                            + tesorosEncontrados + "/" + tablero.TOTAL_TESOROS + "). ¡Sigue buscando!");
                }
            }
        }

        int puntosTesoros = tesorosEncontrados * 50;
        int puntosVidas = vidas * 25;
        int penalizacionMovimientos = movimientosValidos * 2;
        int puntajeFinal = puntosTesoros + puntosVidas - penalizacionMovimientos;
        if (puntajeFinal < 0) {
            puntajeFinal = 0;
        }

        String resultadoTexto = gano ? "VICTORIA" : (abandono ? "ABANDONO / DERROTA" : "DERROTA");
        jugador.registrarResultadoPartida(gano, puntajeFinal);

        System.out.println("\n================ RESULTADO ================");
        System.out.println("Jugador: " + jugador.getAlias());
        System.out.println("Resultado: " + resultadoTexto);
        System.out.println("Tesoros encontrados: " + tesorosEncontrados + "/" + tablero.TOTAL_TESOROS);
        System.out.println("Trampas activadas: " + trampasActivadas);
        System.out.println("Vidas restantes: " + vidas);
        System.out.println("Movimientos válidos: " + movimientosValidos);
        System.out.println("-------------------------------------------");
        System.out.println("Puntos por tesoros: " + puntosTesoros);
        System.out.println("Puntos por vidas: " + puntosVidas);
        System.out.println("Penalización: -" + penalizacionMovimientos);
        System.out.println("PUNTAJE FINAL: " + puntajeFinal);
        System.out.println("===========================================");
    }
*/
    private void mostrarInstrucciones() {
        System.out.println("\n--- INSTRUCCIONES DEL JUEGO ---");
        System.out.println("1. Registra un jugador con un alias único y selecciona tu código para iniciar.");
        System.out.println("2. Comienzas en [0][0] con " + VIDAS_INICIALES + " vidas en un tablero de 8x8.");
        System.out.println("3. Muévete con W (arriba), S (abajo), A (izquierda) y D (derecha).");
        System.out.println("4. Recoge los " + tablero.TOTAL_TESOROS + " tesoros ocultos y luego ve a la salida en [7][7] para ganar.");
        System.out.println("5. Evita las " + tablero.TOTAL_TRAMPAS + " trampas ocultas (restan 1 vida) y los " + tablero.TOTAL_OBSTACULOS + " obstáculos (#).");
        System.out.println("6. Puntaje: (tesoros * 50) + (vidas * 25) - (movimientosValidos * 2), mínimo 0.");
    }

    private void mostrarAcercaDe() {
        System.out.println("\n--- ACERCA DE ---");
        System.out.println("Proyecto: Treasure Hunt CR (Pura Vida Games S.A.)");
        System.out.println("Curso: Programación I | Universidad Latina de Costa Rica - Sede Pérez Zeledón");
        System.out.println("Profesor: MSc. Ing. Marlon Angulo Segura");
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
            }
        }
    }

    private String leerTextoNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo es obligatorio y no puede quedar vacío.");
        }
    }
}
