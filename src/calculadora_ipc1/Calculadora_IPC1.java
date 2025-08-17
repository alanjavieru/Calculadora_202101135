package calculadora_ipc1;

import java.util.Scanner;

public class Calculadora_IPC1 {

    static int numeroA;
    static int numeroB;
    static int resultado;
    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;


// Ciclo de listado de opciones         
        do {
        System.out.println("------------ Bienvenido al menú ------------------");
        System.out.println("1. Calcular suma");
        System.out.println("2. Calcular resta");
        System.out.println("3. Calcular multiplicación");
        System.out.println("4. Calcular división");
        System.out.println("5. Calcular potencia");
        System.out.println("6. Calcular raiz");
        System.out.println("7. Salir");

        System.out.println("Por favor seleccione una opción");
        
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    suma();
                    break;
                case 2:
                    resta();
                    break;
                case 3:
                    multiplicacion();
                    break;
                case 4:
                    division();
                    break;
                case 5:
                    potencia();
                    break;
                case 6:
                    raiz();
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Opción inválida, por favor seleccione una de las opciones");
            }
        } while (opcion != 7);
        System.out.println("El programa ha finalizado");
    }

    // Método para calcular la suma 
    static void suma() {
        System.out.println("-------------- OPERACIÓN DE SUMA --------------");
        System.out.println("Ingrese el primer número");
        numeroA = teclado.nextInt();

        System.out.println("Ingrese el segundo número");
        numeroB = teclado.nextInt();

        int resultado = numeroA + numeroB;
        System.out.println("El resultado es: " + resultado);
    }

    // Método para calcular la resta 
    static void resta() {
        System.out.println("-------------- OPERACIÓN DE RESTA --------------");
        System.out.println("Ingrese el primer número");
        numeroA = teclado.nextInt();

        System.out.println("Ingrese el segundo número");
        numeroB = teclado.nextInt();

        int resultado = numeroA - numeroB;
        System.out.println("El resultado es: " + resultado);
    }

    // Método para calcular la multiplicación
    static void multiplicacion() {
        System.out.println("-------------- OPERACIÓN DE MULTIPLICACIÓN --------------");
        System.out.println("Ingrese el primer número");
        numeroA = teclado.nextInt();

        System.out.println("Ingrese el segundo número");
        numeroB = teclado.nextInt();

        int resultado = numeroA * numeroB;
        System.out.println("El resultado es: " + resultado);
    }

    // Método para calcular la división
    static void division() {
        System.out.println("-------------- OPERACIÓN DE DIVISIÓN --------------");
        System.out.println("Ingrese el primer número");
        numeroA = teclado.nextInt();

        System.out.println("Ingrese el segundo número");
        numeroB = teclado.nextInt();

        int resultado = numeroA / numeroB;
        System.out.println("El resultado es: " + resultado);
    }

    // Método para calcular la potencia 
    static void potencia() {
        System.out.println("-------------- OPERACIÓN DE POTENCIA --------------");
        System.out.println("Ingrese el número base");
        numeroA = teclado.nextInt();

        System.out.println("Ingrese el número exponente");
        numeroB = teclado.nextInt();

        double doubleA = numeroA; 
        double doubleB = numeroB; 
        double resultado = Math.pow(doubleA, doubleB);
        System.out.println("El resultado es: " + resultado);
    }

    // Método para calcular la raiz 
    static void raiz() {
        System.out.println("-------------- OPERACIÓN DE RAÍZ --------------");
        System.out.println("Ingrese el número");
        numeroA = teclado.nextInt();
         double doubleA = numeroA; 
        double resultado = Math.sqrt(doubleA); 
        System.out.println("El resultado es: " + resultado);
    }

}
