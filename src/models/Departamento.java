package models;
import java.util.ArrayList;

public class Departamento {

    private String nombre;
    private ArrayList<Empleado> empleados; // Lista dinámica donde se almacenan los empleados del departamento.

    public Departamento(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>(); // Se inicializa la lista para poder agregar empleados desde el inicio.
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado); // Agrega un empleado al departamento.
    }

    public void eliminarEmpleado(int id) {
        empleados.removeIf(e -> e.getId() == id); // Elimina de la lista el empleado cuyo id coincida.
    }

    public void mostrarInfo() {
        System.out.println("Departamento: " + nombre);
        System.out.println("Empleados asignados:");
        for (Empleado e : empleados) { // Recorre todos los empleados del departamento y muestra su información.
            e.mostrarInfo();
        }
    }

    public ArrayList<Empleado> getEmpleados() {
        return empleados; // Retorna la lista completa de empleados del departamento.
    }

}