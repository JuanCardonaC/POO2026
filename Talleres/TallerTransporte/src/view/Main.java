package view;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.Train;
import domain.TransportService;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Console view class responsible for user interaction and managing the transport services array.
 */
public class Main {
    private static final int INITIAL_CAPACITY = 10;

    private static TransportService[] services = new TransportService[INITIAL_CAPACITY];
    private static int serviceCount = 0;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option = 0;

        do {
            printMenu();
            try {
                option = readInt("Seleccione una opcion: ");
                System.out.println();

                switch (option) {
                    case 1:
                        createServiceMenu();
                        break;
                    case 2:
                        showAllServices();
                        break;
                    case 3:
                        findServiceById();
                        break;
                    case 4:
                        showTotalFare();
                        break;
                    case 5:
                        System.out.println("Saliendo del programa. Hasta luego.");
                        break;
                    default:
                        System.out.println("Opcion no valida. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero valido.");
            }
            System.out.println();
        } while (option != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("==========================================");
        System.out.println("   SISTEMA DE SERVICIOS DE TRANSPORTE");
        System.out.println("==========================================");
        System.out.println("1. Crear un nuevo servicio de transporte");
        System.out.println("2. Mostrar todos los servicios");
        System.out.println("3. Consultar un servicio por ID");
        System.out.println("4. Calcular valor total de las tarifas");
        System.out.println("5. Salir");
        System.out.println("==========================================");
    }

    private static void createServiceMenu() {
        System.out.println("Seleccione el tipo de transporte:");
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train (Tren)");
        System.out.println("4. Airplane (Avion)");
        System.out.println("5. Boat (Barco)");

        try {
            int typeOption = readInt("Tipo de servicio: ");
            if (typeOption < 1 || typeOption > 5) {
                System.out.println("Error: Tipo de servicio no valido.");
                return;
            }

            String id = readString("Ingrese el ID unico del servicio: ");
            if (findById(id) != null) {
                System.out.println("Error: Ya existe un servicio con el ID '" + id + "'.");
                return;
            }

            TransportService newService = buildService(typeOption, id);
            addService(newService);
            System.out.println("Servicio creado exitosamente:");
            printServiceDetails(newService);
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        }
    }

    private static TransportService buildService(int typeOption, String id) {
        switch (typeOption) {
            case 1: {
                double baseFare = readDouble("Tarifa base: ");
                double distance = readDouble("Distancia recorrida (km): ");
                double ratePerKm = readDouble("Valor por kilometro: ");
                return new Taxi(id, distance, ratePerKm, baseFare);
            }
            case 2: {
                int passengers = readInt("Numero de pasajeros: ");
                double farePerPassenger = readDouble("Valor fijo por pasajero: ");
                return new Bus(id, passengers, farePerPassenger);
            }
            case 3: {
                double distance = readDouble("Distancia recorrida (km): ");
                double ratePerKm = readDouble("Valor por kilometro: ");
                double railwayFee = readDouble("Cargo fijo ferroviario: ");
                return new Train(id, distance, ratePerKm, railwayFee);
            }
            case 4: {
                double baseFare = readDouble("Tarifa base: ");
                double luggageWeight = readDouble("Peso del equipaje (kg): ");
                double ratePerKg = readDouble("Valor por kilogramo: ");
                return new Airplane(id, baseFare, luggageWeight, ratePerKg);
            }
            case 5: {
                double baseFare = readDouble("Tarifa base: ");
                double distance = readDouble("Distancia recorrida (km): ");
                double ratePerKm = readDouble("Valor por kilometro: ");
                double boardingFee = readDouble("Cargo fijo de embarque: ");
                return new Boat(id, distance, ratePerKm, baseFare, boardingFee);
            }
            default:
                throw new IllegalArgumentException("Tipo de transporte no soportado.");
        }
    }

    private static void addService(TransportService service) {
        if (serviceCount == services.length) {
            services = Arrays.copyOf(services, services.length * 2);
        }
        services[serviceCount++] = service;
    }

    private static void showAllServices() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios de transporte registrados.");
            return;
        }

        System.out.println("--- Lista de Servicios Registrados ---");
        for (int i = 0; i < serviceCount; i++) {
            printServiceDetails(services[i]);
        }
    }

    private static void findServiceById() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios de transporte registrados.");
            return;
        }

        String id = readString("Ingrese el ID del servicio a consultar: ");
        TransportService found = findById(id);

        if (found == null) {
            System.out.println("No se encontro ningun servicio con el ID '" + id + "'.");
        } else {
            System.out.println("--- Informacion del Servicio ---");
            printServiceDetails(found);
        }
    }

    private static void showTotalFare() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios de transporte registrados.");
            return;
        }

        double total = 0;
        for (int i = 0; i < serviceCount; i++) {
            total += services[i].calculateFare();
        }
        System.out.printf("Valor total de las tarifas (%d servicios): $%.2f%n", serviceCount, total);
    }

    private static TransportService findById(String id) {
        if (id == null) {
            return null;
        }
        String normalizedId = id.trim();
        for (int i = 0; i < serviceCount; i++) {
            if (services[i].getId().equalsIgnoreCase(normalizedId)) {
                return services[i];
            }
        }
        return null;
    }

    private static void printServiceDetails(TransportService service) {
        System.out.println(service.toString());
        System.out.println("  Desglose: " + service.getFareBreakdown());
        System.out.printf("  Tarifa calculada: $%.2f%n", service.calculateFare());
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }
}
