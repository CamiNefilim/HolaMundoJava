package latinasincloud;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hola Mundo!");

        Scanner teclado = new Scanner(System.in);
        int opcionIngresada = 0;
        do{
            System.out.println("--- Menú ---");
            System.out.println("1. Saludar");
            System.out.println("2. Número postivo o negativo");
            System.out.println("3. Área de un triángulo");
            System.out.println("4. Año bisiesto");
            System.out.println("5. Despedida");
            System.out.print("> Selecciona una opción: ");
            opcionIngresada = teclado.nextInt();
            //Limpia buffer
            teclado.nextLine();
            //Evalua la opción ingresada
            switch (opcionIngresada){
                case 1:
                    System.out.println("> Ingrese su nombre:");
                    String nombre = teclado.nextLine();
                    System.out.println("¡Hola "+nombre+"! Espero que tengas un gran día 🌞");
                    break;
                case 2:
                    System.out.print("Ingresa un número: ");
                    int numero = teclado.nextInt();
                    teclado.nextLine();
                    if (numero > 0) {
                        System.out.println("El número es positivo.");
                    } else if (numero < 0) {
                        System.out.println("El número es negativo.");
                    } else {
                        System.out.println("El número es cero.");
                    }
                    break;
                case 3:
                    System.out.print("Ingresa la base del triángulo: ");
                    double base = teclado.nextDouble();
                    System.out.print("Ingresa la altura del triángulo: ");
                    double altura = teclado.nextDouble();
                    //Limpiar buffer
                    teclado.nextLine();
                    double area = (base * altura) / 2;
                    System.out.println("El área del triángulo es: " + area);
                    break;
                case 4:
                    System.out.print("Ingresa un año: ");
                    int año = teclado.nextInt();
                    //Limpieza buffer
                    teclado.nextLine();
                    boolean esBisiesto = (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);
                    if (esBisiesto) {
                        System.out.println("El año " + año + " es bisiesto.");
                    } else {
                        System.out.println("El año " + año + " no es bisiesto.");
                    }
                    break;
                case 5:
                    System.out.println("Gracias! Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción ingresada no es válida. Intente nuevamente.");
                    break;
            }
        }while(opcionIngresada != 5);
        teclado.close();
    }
}