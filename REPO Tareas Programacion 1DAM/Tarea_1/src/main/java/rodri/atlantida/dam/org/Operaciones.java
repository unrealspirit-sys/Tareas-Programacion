package rodri.atlantida.dam.org;

import java.util.Scanner;

public class Operaciones {
    //Función leer seleccion para operacion
    public static int leerSeleccion(Scanner sc){
        IO.println("Por favor eliga un numero según la operacion deseada: \n1: se muestra la suma de los dos números. \n2: se muestra " +
                "la resta del primer número menos el segundo.\n3: se muestra el producto de los números.\n4: se muestra la división " +
                "del primer número por el segundo.\n5: se muestra el primer número elevado al segundo número.\nOtros números o carácter inválido dará error.");
        int seleccionado = 0; //variable para guardar el número scaneado
        do {
            while (!sc.hasNextInt()) {//mientras el buffer del scanner no sea un int, imprimir mensaje de error
                IO.println("Error ! Debe ingresar un número.");
                sc.next(); //Depurar scanner
                IO.print("Ingrese un número del 1 al 5: ");
            }
            seleccionado = sc.nextInt();//descartado la opción de q no sea un int, solo queda q el dato introducido es int.
            if (seleccionado < 1 || seleccionado > 5) {//Si es menor q 1 y mayor q 5, mostramos error.
                IO.println("Error: El número debe estar entre 1 y 5.");
            }
        } while (seleccionado < 1 || seleccionado > 5);//Mientras lo introducido no cumpla los parámetros, hacer: el código
        return seleccionado;
    }
    //Función para las operaciones
    public static void operaciones (Scanner sc, double num1, double num2) {
        int operacionElegida = leerSeleccion(sc);
        //switch
        switch (operacionElegida){
            case 1:
                double suma= num1+num2;
                IO.println("El resultado de la suma es: "+ suma);
                break;
            case 2:
                double resta = num1 - num2;
                IO.println("El resultado de la resta es: "+ resta);
                break;
            case 3:
                double multiplicacion = num1 * num2;
                IO.println("El resultado de la multiplicacion es: "+ multiplicacion);
                break;
            case 4:
                if( num2 == 0) IO.println("error. No se puede dividir entre 0 Vuelve a elegir los valores");
                else {
                    double div = num1 / num2;
                    IO.println("El resultado de la division es: "+ div);
                }
                break;
            case 5:
                double pow = Math.pow(num1, num2);
                IO.println("El resultado de la potencia es: "+ pow);
                break;
            default:
                IO.println("Error desconocido");
        }
    }
}
