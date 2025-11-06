/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empleado;

/**
 *
 * @author Erick
 */

/*Clase para el empleado a tiempo completo con los mismos atributos que la clase
empleado*/
public class EmpleadoCompleto extends Empleado {
    public EmpleadoCompleto(String nombre, String apellido, int id, float salarioBase){
        super(nombre, apellido, id, salarioBase);
    }
    
    /*Método para calcular el salario según:
    salario base + 10% del salario base*/
    @Override
    public float calcularSalario(){
        this.salarioFinal = (float) (this.salarioBase + (this.salarioBase*0.1));
        return this.salarioFinal;
    }
}
