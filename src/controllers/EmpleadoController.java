package controllers;

import java.util.ArrayList;
import java.util.List;
import models.Empleado;

public class EmpleadoController {
    
    private List<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado (Empleado e) {
       empleados.add(e);
    }
   
    public List<Empleado> listarEmpleados() {
         return empleados;
    }
   
    // 
    public boolean actualizarEmpleado(int id, String nombre, String tipo, double salario, int desempeño) {
    for (Empleado e : empleados) {
        if (e.getId() == id) {
            e.setNombre(nombre);
            e.setTipo(tipo);
            e.setSalario(salario); 
            e.setDesempeño(desempeño); 
            return true;
        }
    }
    return false;
}
   
    public boolean eliminarEmpleado(int id) {
        return empleados.removeIf(e -> e.getId() == id);
    }
}