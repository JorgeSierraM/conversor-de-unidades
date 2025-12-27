package com.threecode;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int opcion;
        final int DISTANCIA = 1;
        final int TEMPERATURA = 2;
        final int PESO = 3;
        final int SALIR = 4;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("-------------------------------------");
            System.out.println("===Conversor de unidades===");
            System.out.println("QUe unidad deseas convertir?");
            System.out.println("1. Distancia");
            System.out.println("2. Temperatura");
            System.out.println("3. Peso");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = scanner.nextInt();

            if (opcion >= DISTANCIA && opcion <= SALIR) {
                switch (opcion) {
                    case DISTANCIA:
                        System.out.println("\nHas seleccionado convertir Distancia.");
                        convertidorDistancia(scanner);
                        break;
                    case TEMPERATURA:
                        System.out.println("\nHas seleccionado convertir Temperatura.");
                        convertidorTemperatura(scanner);
                        break;
                    case PESO:
                        System.out.println("\nHas seleccionado convertir Peso.");
                        convertidorPeso(scanner);
                        break;
                    case SALIR:
                        System.out.println("\nSaliendo del programa.....");
                        break;
                }
            } else {
                System.out.println("Opcion no valida. Por favor, selecciona una opcion del 1 al 4.\n");
            }
        } while (opcion != SALIR);
        scanner.close();
        System.out.println("-------------------------------------");
    }

    private static void convertidorPeso(Scanner scanner) {
        final int KILOGRAMOS_A_LIBRAS = 1;
        final int LIBRAS_A_KILOGRAMOS = 2;
        int subOpcion;

        do {
            System.out.println("-------------------------------------");
            System.out.println("Que unidad de peso deseas convertir?");
            System.out.println("1. Kilogramos a Libras");
            System.out.println("2. Libras a Kilogramos");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            subOpcion = scanner.nextInt();

            if (subOpcion == KILOGRAMOS_A_LIBRAS) {
                System.out.print("Ingresa la cantidad en Kilogramos: ");
                double kilogramos = scanner.nextDouble();
                double libras = kilogramos * 2.20462;
                System.out.println("El peso que ingresaste es " + kilogramos + " kilogramos y lo convertimos a "
                        + libras + " libras.");

                System.out.println("Quieres seguir convirtiendo pesos?");
                System.out.println("1. Si");
                System.out.println("0. No");
                System.out.print("Selecciona una opcion: ");
                subOpcion = scanner.nextInt();
                if (subOpcion == 0) {
                    break;
                }
            } else if (subOpcion == LIBRAS_A_KILOGRAMOS) {
                System.out.print("Ingresa la cantidad en Libras: ");
                double libras = scanner.nextDouble();
                double kilogramos = libras / 2.20462;
                System.out.println("El peso que ingresaste es " + libras + " libras y lo convertimos a " + kilogramos
                        + " kilogramos.");

                System.out.println("Quieres seguir convirtiendo pesos?");
                System.out.println("1. Si");
                System.out.println("0. No");
                System.out.print("Selecciona una opcion: ");
                subOpcion = scanner.nextInt();
                if (subOpcion == 0) {
                    break;
                }
            } else {
                System.out.println("Opcion no valida.\n");
            }
        } while (subOpcion != 0);
        System.out.println("Saliendo de la conversion de peso.");
        System.out.println("-------------------------------------");
    }

    private static void convertidorDistancia(Scanner scanner) {

        final int METROS_A_KILOMETROS = 1;
        final int KILOMETROS_A_METROS = 2;
        int subOpcion;

        do {
            System.out.println("-------------------------------------");
            System.out.println("Que unidad de distancia deseas convertir?");
            System.out.println("1. Metros a Kilometros");
            System.out.println("2. Kilometros a Metros");
            System.out.print("Selecciona una opcion: ");

            subOpcion = scanner.nextInt();

            if (subOpcion == METROS_A_KILOMETROS) {
                System.out.print("Ingresa la cantidad en Metros: ");
                double metros = scanner.nextDouble();
                double kilometros = metros / 1000;
                System.out.println("La distanica que ingresaste es " + metros + " metros y lo convertimos a "
                        + kilometros + " kilometros.");

                System.out.println("Quieres seguir convirtiendo distancias?");
                System.out.println("1. Si");
                System.out.println("0. No");
                System.out.print("Selecciona una opcion: ");
                subOpcion = scanner.nextInt();
                if (subOpcion == 0) {
                    break;
                }
            } else if (subOpcion == KILOMETROS_A_METROS) {
                System.out.print("Ingresa la cantidad en Kilometros: ");
                double kilometros = scanner.nextDouble();
                double metros = kilometros * 1000;
                System.out.println("La distanica que ingresaste es " + metros + " kilomentros y lo convertimos a "
                        + kilometros + " metros.");

                System.out.println("Quieres seguir convirtiendo distancias?");
                System.out.println("1. Si");
                System.out.println("0. No");
                System.out.print("Selecciona una opcion: ");
                subOpcion = scanner.nextInt();
                if (subOpcion == 0) {
                    break;
                }
            } else {
                System.out.println("Opcion no valida.\n");
            }
        } while (subOpcion != 0);
        System.out.println("Saliendo de la conversion de distancia.");
        System.out.println("-------------------------------------");

    }

    private static void convertidorTemperatura(Scanner scanner) {
        final int CELSIUS_A_FAHRENHEIT = 1;
        final int FAHRENHEIT_A_CELSIUS = 2;
        int subOpcion;

        do {
            System.out.println("-------------------------------------");
            System.out.println("Has seleccionado convertir Temperatura.");
            System.out.println("Que unidad de temperatura deseas convertir?");
            System.out.println("1. Celsius a Fahrenheit");
            System.out.println("2. Fahrenheit a Celsius");
            System.out.print("Selecciona una opcion: ");

            subOpcion = scanner.nextInt();

            if (subOpcion == CELSIUS_A_FAHRENHEIT) {
                System.out.print("Ingresa la cantidad en Celsius: ");
                double celsius = scanner.nextDouble();
                double fahrenheit = (celsius * 9 / 5) + 32;
                System.out.println(
                        "La temperatura que ingresaste es " + celsius + "°C y lo convertimos a " + fahrenheit + "°F.");

                System.out.println("Quieres seguir convirtiendo temperaturas?");
                System.out.println("1. Si");
                System.out.println("0. No");
                System.out.print("Selecciona una opcion: ");
                subOpcion = scanner.nextInt();
                if (subOpcion == 0) {
                    break;
                }
            } else if (subOpcion == FAHRENHEIT_A_CELSIUS) {
                System.out.print("Ingresa la cantidad en Fahrenheit: ");
                double fahrenheit = scanner.nextDouble();
                double celsius = (fahrenheit - 32) * 5 / 9;
                System.out.println(
                        "La temperatura que ingresaste es " + fahrenheit + "°F y lo convertimos a " + celsius + "°C.");

                System.out.println("Quieres seguir convirtiendo temperaturas?");
                System.out.println("1. Si");
                System.out.println("0. No");
                System.out.print("Selecciona una opcion: ");
                subOpcion = scanner.nextInt();
                if (subOpcion == 0) {
                    break;
                }
            } else {
                System.out.println("Opcion no valida.\n");
            }
        } while (subOpcion != 0);
        System.out.println("Saliendo de la conversion de temperatura.");
        System.out.println("-------------------------------------");

    }
}