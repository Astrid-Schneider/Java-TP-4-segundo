/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpcuatro;

/**
 *
 * @author SFC
 */
public class Empleado {
    
    //Atributos privados (encapsulamiento)
    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    //Atributo estático compartido
    private static int totalEmpleados = 0;   // contador global
    private static int ultimoId = 0;         // para generar IDs automáticos

    //Constructor 1: recibe todos los atributos
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;            
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;        // cada vez que creo un empleado → +1
    }

    //Constructor 2: recibe solo nombre y puesto
    public Empleado(String nombre, String puesto) {
        this.id = ++ultimoId;    // genera ID automático
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 50000;    // salario por defecto
        totalEmpleados++;
    }

    //Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    //Métodos sobrecargados actualizarSalario
    // 1) Aumento por porcentaje
    public void actualizarSalario(double porcentaje) {
        this.salario += this.salario * (porcentaje / 100.0);
    }

    // 2) Aumento por cantidad fija
    public void actualizarSalario(int aumentoFijo) {
        this.salario += aumentoFijo;
    }

    //toString para mostrar lindo
    @Override
    public String toString() {
        return "Empleado [ID: " + id +
               ", Nombre: " + nombre +
               ", Puesto: " + puesto +
               ", Salario: $" + String.format("%.2f", salario) + "]";
    }

    //Método estático: total empleados
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
    
}
