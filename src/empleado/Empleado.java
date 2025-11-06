/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empleado;

/**
 *
 * @author Erick
 */
public class Empleado {
    protected String nombre;
    protected String apellido;
    protected int id;
    protected float salarioBase;
    protected float salarioFinal;
    
    //Constructor para inicializar: necesario todos los campos
    public Empleado(String nombre, String apellido, int id) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.salarioBase = salarioBase;
    }

    /*Setters para todos los atributos, que permiten editar los mismos si es 
    que existiera algún error en su registro previo*/
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }
    
    /*Getter para retornar id, único atributo que se debe permitir llamar de 
    manera independiente*/
    public int getId() {
        return id;
    }
    
    /*Método para calcular salario que va a ser calculado por cada uno de las
    clases hijas*/
    public float calcularSalario(){
        return salarioFinal;
    }
    
    public String mostrarInformacion(){
        return "Nombre: " + this.nombre + " Apellido: " + this.apellido + 
                " id: " + id + " Salario: " + this.salarioFinal;
    }
}

