/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empleado;

/**
 *
 * @author Erick
 */
public class EmpleadoHoras extends Empleado {
    
    //variables necesarias para el empleado por horas 
    private int numeroHoras;
    private float pagoHora;
    
    //constructor modificado para que esté de acuerdo a lo que se necesita
    public EmpleadoHoras(String nombre, String apellido, int id, float salarioBase
            , int numeroHoras, float pagoHora){
        super(nombre, apellido, id, salarioBase);
        this.numeroHoras = numeroHoras;
        this.pagoHora = pagoHora;
    }
    
    
    /*Método sobreescrito para calular el salario según:
    salario = numero de horas * pago por hora*/
    @Override
    public float calcularSalario(){
        this.salarioFinal = (float) (numeroHoras) * this.pagoHora;
        return this.salarioFinal;
    }
}