package rodri.atlantida.dam.org;
import java.util.Scanner;
/*
 Escribe un programa que solicite al usuario dos números, y después espere un número del usuario (operación elegida):

1: se muestra la suma de los dos números.
2: se muestra la resta del primer número menos el segundo.
3: se muestra el producto de los números.
4: se muestra la división del primer número por el segundo.
5: se muestra el primer número elevado al segundo número.
Otro número o carácter: mensaje de error
Comprobar que se han introducido los dos números, deben ser dos números enteros válidos. El alumno debe impedir
que se realicen operaciones con valores no válidos.
  */
public class Main {
    static void main(String[] args) {
        //Leer Valores
        Scanner sc = new Scanner(System.in);
        double num1 = leerDouble(sc, "Ingresa el primer numero (entero o decimal)");
        double num2 = leerDouble(sc, "Ahora el segundo numero");
        //Llamar a la función
        Operaciones.operaciones(sc,num1, num2);
        sc.close();
    }
    // Funcion para leer valores double
    public static double leerDouble(Scanner sc,String mensaje){
        IO.println(mensaje);
        while (!sc.hasNextDouble()){
            IO.println("Error en el valor elegido");
            sc.nextLine();//depurar scanner
            IO.println("Ingrese un numero entero o double");
        } return sc.nextDouble();
    }
}