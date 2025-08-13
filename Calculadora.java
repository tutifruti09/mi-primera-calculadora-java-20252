// la calculadora debera pedirle al usuario 2 numeros
// y con esos 2 numeros realizar suma,resta,multiplicacion y division y modulo

// entradas: 2, numero 1 y numero 2, ambos ingresados por el usuario
// salidas: 5, una por cada resultado de la operacion aritmetica

import java.util.Scanner;

public class Calculadora {
    public static void main (String[]args){
        Scanner entrada = new Scanner(System.in);

        double numero1, numero2;
        System.out.println("Por favor ingrese el primer numero: ");
        numero1 = entrada.nextDouble();
        entrada.nextLine(); 
        System.out.println("El numero que ingresaste es: " + numero1);
        System.out.println("\n");   //salto de linea


        System.out.println("Por favor ingrese el segundo numero: ");
        numero2 = entrada.nextDouble();
        entrada.nextLine(); 
        System.out.println("El numero que ingresaste es: " + numero2);
        System.out.println("\n");   //salto de linea

        double suma,resta,multiplicacion;
        suma = sumar (numero1, numero2); // llamada a la funcion sumar
        resta = restar (numero1, numero2); // llamada a la funcion restar
        multiplicacion = multiplicar (numero1, numero2); // llamada a la funcion multiplicar

        System.out.println("El resultado de la suma es: " + suma);
        System.out.println("\n");      // salto de linea
        System.out.println("El resultado de la resta es: " + resta);
        System.out.println("\n");      // salto de linea
        System.out.println("El resultado de la multiplicacion es: " + multiplicacion);
        System.out.println("\n");       // salto de linea

        double division;
        division= dividir (numero1, numero2); // llamada a la funcion dividir
        System.out.println("El resultado de la divison es: " + division);
        System.out.println("\n");
        double modulo;
        modulo = modular (numero1, numero2); // llamada a la funcion modular
        System.out.println("El resultado del modulo es: " + modulo);
        System.out.println("\n");


    }

    public static double sumar (double a, double b){
        double suma = a + b;
        return suma;  // la variable suma es retornada al programa prinicipal

    }
    public static double restar (double a, double b){
        double resta = a-b;
        return resta; // la variable resta es retornada al programa principal
    }
    public static double multiplicar (double a, double b){
        return a * b; // la variable multiplicacion es retornada al programa principal
    }
    public static double dividir (double a, double b){
        return  a / b; 
    }
    public static double modular (double a, double b){
        return a % b;

    }
}
