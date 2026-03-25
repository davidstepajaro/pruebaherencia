/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author DAVID
 */
import modelo.Empleado;
import modelo.Gerente;
import controlador.NominaController;

public class pruebaherencia {

    public static void main(String[] args) {

        System.out.println("aprendiendo herencia");
        NominaController control = new NominaController();

        // polimorfismo
        control.registrarEmpleados(new Empleado("edwin gallego", 1000));
        control.registrarEmpleados(new Gerente("Edwin gallego 2", 5000, 500));

        // listado de pagos
        System.out.println("== listado de pagos ==");
        for (Empleado emp : control.obtenerLista()) {
            // aqui es donde actua el polimorfismo
            System.out.println("Nombre: " + emp.getNombre());
            System.out.println("pago: $: " + emp.calcularPago());
            System.out.println("-----------------------------------");
        }

        // sobrecarga
        System.out.println("Prueba de sobrecarga=");

        Empleado busqueda1 = control.buscar("edwin gallego");
        Empleado busqueda2 = control.buscar(1);

        System.out.println("Prueba de sobrecarga busqueda por nombre : " 
            + (busqueda1 != null ? busqueda1.getNombre() : " no existe"));

        System.out.println("Prueba de sobrecarga busqueda por indice : " 
            + (busqueda2 != null ? busqueda2.getNombre() : " no existe"));
    }
}