package models;
import java.util.ArrayList;

public class Empresa {

    private String nombre;
    private ArrayList<Departamento> departamentos; // Lista que almacena los departamentos registrados en la empresa.

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.departamentos = new ArrayList<>(); // Se inicializa la lista para poder agregar departamentos sin errores.
    }

    public void agregarDepartamento(Departamento d) {
        departamentos.add(d); // Agrega un departamento a la empresa.
    }

    public void eliminarDepartamento(String nombreDep) {
        departamentos.removeIf(d -> d.getNombre().equalsIgnoreCase(nombreDep)); // Elimina el departamento cuyo nombre coincida (sin importar mayúsculas/minúsculas).
    }

    public void mostrarDepartamentos() {
        System.out.println("=== Departamentos de " + nombre + " ===");
        for (Departamento d : departamentos) { // Recorre la lista de departamentos y muestra la información de cada uno.
            d.mostrarInfo();
        }
    }

    public ArrayList<Departamento> getDepartamentos() {
        return departamentos; // Retorna la lista completa de departamentos (útil para reportes o recorridos).
    }

}