/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicas;

import java.util.Scanner;
import java.util.Locale;
public class satmachala {
  // Función 1: Validar Lectura
    public static boolean ValidarLectura(double nivel) {
        return nivel >= 0.0 && nivel <= 500.0;
    }

    // Función 2: Clasificar Riesgo
    public static String ClasificarRiesgo(double nivel) {
        String estadoRiesgo;
        if (nivel < 100.0) {
            estadoRiesgo = "NORMAL";
        } else {
            if (nivel >= 100.0 && nivel < 200.0) {
                estadoRiesgo = "PRECAUCIÓN";
            } else {
                if (nivel >= 200.0 && nivel < 350.0) {
                    estadoRiesgo = "ALERTA";
                } else {
                    estadoRiesgo = "CRÍTICO";
                }
            }
        }
        return estadoRiesgo;
    }

    // Subproceso 1: Mostrar Menú
    public static void MostrarMenu() {
        System.out.println("==================================================");
        System.out.println("    SISTEMA DE ALERTA TEMPRANA - SAT-MACHALA       ");
        System.out.println("==================================================");
        System.out.println("1. Registrar lecturas del nivel del agua por zona");
        System.out.println("2. Consultar el estado de una zona");
        System.out.println("3. Visualizar el estado general de las zonas");
        System.out.println("4. Identificar zonas en alerta o condición crítica");
        System.out.println("5. Consultar el historial de lecturas");
        System.out.println("6. Mostrar estadísticas y resumen de alertas");
        System.out.println("7. Finalizar el programa");
        System.out.println("--------------------------------------------------");
        System.out.print("Seleccione una opción (1-7): ");
    }

    // Subproceso 2: Mostrar Estado General
    public static void MostrarEstadoGeneral(String[] nombresZonas, String[] estadosZonas) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println("      ESTADO GENERAL DE LAS ZONAS DE MACHALA      ");
        System.out.println("==================================================");
        System.out.println("ID | Nombre de la Zona / Canal       | Estado Actual");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + "  | " + nombresZonas[i] + "          | " + estadosZonas[i]);
        }
        System.out.println("==================================================");
        System.out.println();
    }

    // Algoritmo Principal (main)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        String[] zonas = new String[4];
        String[] estados = new String[4];
        double[][] historial = new double[3][4]; // [jornada 0..2][zona 0..3]

        int opcion = 0;
        int idZona;
        int contadorAlertas = 0;
        double lecturaActual;
        double totalNivel, promedioNivel;
        boolean validacionOk;
        String estadoActual;

        zonas[0] = "Puerto Bolívar       ";
        zonas[1] = "Las Brisas           ";
        zonas[2] = "Urseza y Vergeles     ";
        zonas[3] = "El Coco              ";

        for (int i = 0; i < 4; i++) {
            estados[i] = "NORMAL";
            for (int j = 0; j < 3; j++) {
                historial[j][i] = 50.0;
            }
        }

        while (opcion != 7) {
            MostrarMenu();
            while (!scanner.hasNextInt()) {
                System.out.println();
                System.out.println("[ERROR] Opción no válida. Por favor ingrese un número del 1 al 7.");
                System.out.println();
                scanner.next();
                MostrarMenu();
            }
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println();
                    System.out.println("--- REGISTRO DE LECTURAS DEL NIVEL DEL AGUA ---");
                    System.out.println("Zona 1: Puerto Bolivar");
                    System.out.println("Zona 2: Las Brisas");
                    System.out.println("Zona 3: Urseza y Vergeles");
                    System.out.println("Zona 4: El Coco");
                    System.out.println("Ingrese el ID de la zona a registrar (1 al 4): ");
                    idZona = scanner.nextInt();

                    if (idZona >= 1 && idZona <= 4) {
                        int idx = idZona - 1; // Adaptación de índice Java (0 a 3)
                        do {
                            System.out.println("Ingrese el nivel actual del agua en cm (Escala 0.0 a 500.0): ");
                            while (!scanner.hasNextDouble()) {
                                System.out.println("[ERROR] Valor fuera de rango. Intente nuevamente.");
                                scanner.next();
                                System.out.println("Ingrese el nivel actual del agua en cm (Escala 0.0 a 500.0): ");
                            }
                            lecturaActual = scanner.nextDouble();
                            validacionOk = ValidarLectura(lecturaActual);
                            if (!validacionOk) {
                                System.out.println("[ERROR] Valor fuera de rango. Intente nuevamente.");
                            }
                        } while (!validacionOk);

                        estadoActual = ClasificarRiesgo(lecturaActual);
                        estados[idx] = estadoActual;
                        
                        // Desplazamiento de historial (filas de la matriz)
                        historial[0][idx] = historial[1][idx];
                        historial[1][idx] = historial[2][idx];
                        historial[2][idx] = lecturaActual;

                        System.out.println("[ÉXITO] Lectura registrada correctamente para " + zonas[idx]);
                        System.out.println("Estado clasificado: " + estadoActual);

                        if (estadoActual.equals("ALERTA") || estadoActual.equals("CRÍTICO")) {
                            contadorAlertas = contadorAlertas + 1;
                            System.out.println("[ALERTA TEMPRANA] ¡Atención! Nivel de riesgo detectado en " + zonas[idx]);
                        }
                    } else {
                        System.out.println("[ERROR] ID de zona inválido.");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println();
                    System.out.println("--- CONSULTAR ESTADO DE UNA ZONA ---");
                    System.out.println("Zona 1: Puerto Bolivar");
                    System.out.println("Zona 2: Las Brisas");
                    System.out.println("Zona 3: Urseza y Vergeles");
                    System.out.println("Zona 4: El Coco");
                    System.out.println("Ingrese el ID de la zona a consultar (1 al 4): ");
                    idZona = scanner.nextInt();

                    if (idZona >= 1 && idZona <= 4) {
                        int idx = idZona - 1;
                        System.out.println("--------------------------------------------------");
                        System.out.println("Zona: " + zonas[idx]);
                        System.out.println("Estado Actual: " + estados[idx]);
                        System.out.println("Última lectura registrada: " + historial[2][idx] + " cm");
                        System.out.println("--------------------------------------------------");
                    } else {
                        System.out.println("[AVISO] La zona ingresada no se encuentra registrada en el sistema.");
                    }
                    System.out.println();
                    break;

                case 3:
                    MostrarEstadoGeneral(zonas, estados);
                    break;

                case 4:
                    System.out.println();
                    System.out.println("--- ZONAS EN ALERTA O CONDICIÓN CRÍTICA ---");
                    System.out.println("Zonas monitoreadas que requieren atención inmediata:");
                    System.out.println("--------------------------------------------------");
                    for (int i = 0; i < 4; i++) {
                        if (estados[i].equals("ALERTA") || estados[i].equals("CRÍTICO")) {
                            System.out.println("-> Zona ID " + (i + 1) + ": " + zonas[i] + " [Estado: " + estados[i] + "]");
                        }
                    }
                    System.out.println("Total de incidencias críticas detectadas: " + contadorAlertas);
                    System.out.println("--------------------------------------------------");
                    System.out.println();
                    break;

                case 5:
                    System.out.println();
                    System.out.println("--- HISTORIAL DE LECTURAS (MATRIZ) ---");
                    System.out.println("Momento  | Puerto B. | Las Brisas | Urseza | El Coco");
                    System.out.println("--------------------------------------------------");
                    for (int j = 0; j < 3; j++) {
                        System.out.println("Jornada " + (j + 1) + " | " + historial[j][0] + " cm   | " + historial[j][1] + " cm    | " + historial[j][2] + " cm   | " + historial[j][3] + " cm");
                    }
                    System.out.println("==================================================");
                    System.out.println();
                    break;

                case 6:
                    System.out.println();
                    System.out.println("--- ESTADÍSTICAS Y RESUMEN GENERAL ---");
                    totalNivel = 0;
                    for (int i = 0; i < 4; i++) {
                        totalNivel = totalNivel + historial[2][i];
                    }
                    promedioNivel = totalNivel / 4;
                    System.out.println("Promedio general de nivel de agua actual: " + promedioNivel + " cm");
                    System.out.println("Cantidad acumulada de alertas emitidas: " + contadorAlertas);
                    System.out.println("Estado del sistema: OPERATIVO (Conectado a Dashboard Web)");
                    System.out.println("==================================================");
                    System.out.println();
                    break;

                case 7:
                    System.out.println();
                    System.out.println("Finalizando el sistema SAT-Machala. ¡Hasta pronto!");
                    System.out.println();
                    break;

                default:
                    System.out.println();
                    System.out.println("[ERROR] Opción no válida. Por favor ingrese un número del 1 al 7.");
                    System.out.println();
                    break;
            }
        }
        scanner.close();
    }  
}
