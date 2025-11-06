/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empleado;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Erick
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Variable para leer datos
        Scanner leer = new Scanner(System.in);
        //Declaración de arraylist empleados
        ArrayList<Empleado> empleados = new ArrayList<>(5);
        //variables necesarias para crear objetos
        String nombre;
        String apellido;
        String tipoEmpleado = "";
        int id;
        float salarioBase;
        int numeroHoras;
        float pagoHora;
        boolean nuevo = true;
        String comprobarNuevo;
        while (nuevo) {
            System.out.println("Desea ingresar nuevo empleado: 'S'(sí) 'N'(no)");
            comprobarNuevo = leer.nextLine();
            if (comprobarNuevo.equals('N')) {
                nuevo = false;
            }
            if (nuevo) {
                //Solicitar datos del empleado
                System.out.println("Ingrese el nombre del empleado:");
                nombre = leer.nextLine();
                System.out.println("Ingrese el apellido del empleado:");
                apellido = leer.nextLine();
                System.out.println("Ingrese el id del empleado:");
                id = leer.nextInt();

                //Verificar si es empleado por horas o tiempo completo
                while (!tipoEmpleado.equals('S') || !tipoEmpleado.equals('N')) {
                    System.out.println("Si es empleado por horas Ingrese 'S', caso contrario"
                            + "ingrese 'N':");
                    tipoEmpleado = leer.nextLine();
                    if (tipoEmpleado.equals('S')) {
                        System.out.println("Ingrese la cantidad de horas trabajadas");
                        numeroHoras = leer.nextInt();
                        System.out.println("Ingrese el pago por hora:");
                        pagoHora = leer.nextFloat();
                        EmpleadoHoras e = new EmpleadoHoras(nombre, apellido, id, numeroHoras, pagoHora);
                        System.out.println(e.mostrarInformacion());
                    } else if (tipoEmpleado.equals('N')) {
                        System.out.println("Ingrese el salario base:");
                        salarioBase = leer.nextFloat();
                        EmpleadoCompleto ec = new EmpleadoCompleto(nombre, apellido, id,salarioBase);
                        System.out.println(ec.mostrarInformacion());
                    } else {
                        System.out.println("Ingrese una opción correcta");
                    }
                }
                
            } else {
                break;
            }
        }
        
    }

}
