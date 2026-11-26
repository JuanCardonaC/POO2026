package view;

import domain.Circle;
import domain.Ellipse;
import domain.Rectangle;
import domain.Shape;
import domain.Square;
import domain.Triangle;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

/**
 * Console view and entry point for managing geometric shapes stored in a Shape[] array.
 */
public class Main {

    private static final int INITIAL_CAPACITY = 10;

    private static Shape[] shapes = new Shape[INITIAL_CAPACITY];
    private static int shapeCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("====================================================");
        System.out.println("   GESTION DE FIGURAS GEOMETRICAS (POO)");
        System.out.println("====================================================");

        while (running) {
            printMainMenu();
            Integer option = readInt(scanner, "Seleccione una opcion (1-5): ");
            if (option == null) {
                break;
            }

            switch (option) {
                case 1 -> handleCreateShape(scanner);
                case 2 -> handleShowAllShapes();
                case 3 -> handleFindShapeById(scanner);
                case 4 -> handleShowTotals();
                case 5 -> {
                    System.out.println("Saliendo del programa. Hasta luego.");
                    running = false;
                }
                default -> System.out.println("Opcion no valida. Ingrese un numero entre 1 y 5.");
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Crear nueva figura");
        System.out.println("2. Mostrar todas las figuras almacenadas");
        System.out.println("3. Consultar figura por id");
        System.out.println("4. Calcular area total y perimetro total");
        System.out.println("5. Salir");
    }

    private static void handleCreateShape(Scanner scanner) {
        System.out.println("\n--- CREAR NUEVA FIGURA ---");
        System.out.println("1. Cuadrado (Square)");
        System.out.println("2. Rectangulo (Rectangle)");
        System.out.println("3. Triangulo (Triangle)");
        System.out.println("4. Circulo (Circle)");
        System.out.println("5. Elipse (Ellipse)");

        Integer shapeType = readInt(scanner, "Seleccione el tipo de figura (1-5): ");
        if (shapeType == null) {
            return;
        }
        if (shapeType < 1 || shapeType > 5) {
            System.out.println("Tipo de figura no valido.");
            return;
        }

        String id = readLine(scanner, "Ingrese el id unico de la figura: ");
        if (id == null) {
            return;
        }
        String normalizedId = id.trim();
        if (normalizedId.isEmpty()) {
            System.out.println("Error: el id no puede estar vacio.");
            return;
        }
        if (findShapeById(normalizedId) != null) {
            System.out.println("Error: ya existe una figura registrada con el id '" + normalizedId + "'.");
            return;
        }

        Double x = readDouble(scanner, "Ingrese la coordenada x del centro: ");
        Double y = readDouble(scanner, "Ingrese la coordenada y del centro: ");
        if (x == null || y == null) {
            return;
        }

        try {
            Shape newShape = buildShape(shapeType, id, x, y, scanner);
            if (newShape == null) {
                return;
            }
            addShape(newShape);
            System.out.println("Figura registrada exitosamente:");
            printShapeDetails(newShape);
        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear la figura: " + e.getMessage());
        }
    }

    private static Shape buildShape(int shapeType, String id, double x, double y, Scanner scanner) {
        switch (shapeType) {
            case 1 -> {
                Double side = readDouble(scanner, "Ingrese la longitud del lado: ");
                return (side == null) ? null : new Square(id, x, y, side);
            }
            case 2 -> {
                Double width = readDouble(scanner, "Ingrese el ancho: ");
                Double height = readDouble(scanner, "Ingrese el alto: ");
                return (width == null || height == null) ? null : new Rectangle(id, x, y, width, height);
            }
            case 3 -> {
                Double sideA = readDouble(scanner, "Ingrese el lado A: ");
                Double sideB = readDouble(scanner, "Ingrese el lado B: ");
                Double sideC = readDouble(scanner, "Ingrese el lado C: ");
                return (sideA == null || sideB == null || sideC == null)
                        ? null
                        : new Triangle(id, x, y, sideA, sideB, sideC);
            }
            case 4 -> {
                Double radius = readDouble(scanner, "Ingrese el radio: ");
                return (radius == null) ? null : new Circle(id, x, y, radius);
            }
            case 5 -> {
                Double semiMajorAxis = readDouble(scanner, "Ingrese el semieje mayor: ");
                Double semiMinorAxis = readDouble(scanner, "Ingrese el semieje menor: ");
                return (semiMajorAxis == null || semiMinorAxis == null)
                        ? null
                        : new Ellipse(id, x, y, semiMajorAxis, semiMinorAxis);
            }
            default -> throw new IllegalArgumentException("Unsupported shape type: " + shapeType);
        }
    }

    private static void handleShowAllShapes() {
        System.out.println("\n--- FIGURAS ALMACENADAS (" + shapeCount + ") ---");
        if (shapeCount == 0) {
            System.out.println("No hay figuras registradas.");
            return;
        }

        for (int i = 0; i < shapeCount; i++) {
            printShapeDetails(shapes[i]);
        }
    }

    private static void handleFindShapeById(Scanner scanner) {
        System.out.println("\n--- CONSULTAR FIGURA POR ID ---");
        if (shapeCount == 0) {
            System.out.println("No hay figuras registradas.");
            return;
        }

        String id = readLine(scanner, "Ingrese el id a buscar: ");
        if (id == null) {
            return;
        }

        Shape found = findShapeById(id.trim());
        if (found == null) {
            System.out.println("No se encontro ninguna figura con el id '" + id.trim() + "'.");
            return;
        }
        printShapeDetails(found);
    }

    private static void handleShowTotals() {
        System.out.println("\n--- AREA TOTAL Y PERIMETRO TOTAL ---");
        if (shapeCount == 0) {
            System.out.println("No hay figuras registradas.");
            return;
        }

        double totalArea = 0.0;
        double totalPerimeter = 0.0;
        for (int i = 0; i < shapeCount; i++) {
            totalArea += shapes[i].calculateArea();
            totalPerimeter += shapes[i].calculatePerimeter();
        }

        System.out.printf(Locale.US, "Cantidad de figuras : %d%n", shapeCount);
        System.out.printf(Locale.US, "Area total          : %.4f%n", totalArea);
        System.out.printf(Locale.US, "Perimetro total     : %.4f%n", totalPerimeter);
    }

    private static void printShapeDetails(Shape shape) {
        System.out.printf(Locale.US,
                "ID: %-6s | Tipo: %-9s | Centro: (%.2f, %.2f) | Dimensiones: %-40s | Area: %-10.4f | Perimetro: %.4f%n",
                shape.getId(),
                shape.getShapeType(),
                shape.getX(),
                shape.getY(),
                shape.getDimensionsDescription(),
                shape.calculateArea(),
                shape.calculatePerimeter());
    }

    private static void addShape(Shape shape) {
        if (shapeCount == shapes.length) {
            shapes = Arrays.copyOf(shapes, shapes.length * 2);
        }
        shapes[shapeCount++] = shape;
    }

    private static Shape findShapeById(String id) {
        for (int i = 0; i < shapeCount; i++) {
            if (shapes[i].getId().equals(id)) {
                return shapes[i];
            }
        }
        return null;
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    private static Integer readInt(Scanner scanner, String prompt) {
        while (true) {
            String line = readLine(scanner, prompt);
            if (line == null) {
                return null;
            }
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Por favor ingrese un numero entero.");
            }
        }
    }

    private static Double readDouble(Scanner scanner, String prompt) {
        while (true) {
            String line = readLine(scanner, prompt);
            if (line == null) {
                return null;
            }
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Por favor ingrese un numero valido (use punto decimal).");
            }
        }
    }
}
