package models;

public class Reporte {

    public static void generarReporteEmpleado(Empleado e) 
    {
        System.out.println("=== Reporte de Empleado ===");
        e.mostrarInfo(); // Muestra en consola los datos básicos del empleado (según el método mostrarInfo()).
        if (e.getDesempeño() >= 80) 
        { // Evalúa el puntaje de desempeño para clasificarlo en rangos.
            System.out.println("Desempeño: Excelente");
        } else if (e.getDesempeño() >= 50) 
        {
            System.out.println("Desempeño: Aceptable");
        } else 
        {
            System.out.println("Desempeño: Necesita mejorar");
        }
    }

    public static void generarReporteDepartamento(Departamento d) 
    {
        System.out.println("=== Reporte de Departamento: " + d.getNombre() + " ===");
        for (Empleado e : d.getEmpleados()) 
        { // Recorre la lista de empleados del departamento y genera el reporte de cada uno.
            generarReporteEmpleado(e);
        }
    }
}

