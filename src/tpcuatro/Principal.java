/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpcuatro;

/**
 *
 * @author SFC
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1) Crear empleados usando ambos constructores
        Empleado e1 = new Empleado(1, "Ana Lopez", "Gerente", 120000);
        Empleado e2 = new Empleado("Bruno Diaz", "Analista");
        Empleado e3 = new Empleado("Astrid Schneider", "Programadora");

        // 2) Aplicar aumentos de sueldo
        e2.actualizarSalario(10);     
        e3.actualizarSalario(5000);   

        // 3) Mostrar empleados
        System.out.println("=== Lista de empleados ===");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        // 4) Mostrar total de empleados
        System.out.println("\nTotal de empleados creados: " + Empleado.mostrarTotalEmpleados());
    }
    
}
