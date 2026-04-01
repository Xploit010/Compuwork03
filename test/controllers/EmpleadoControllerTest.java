/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package controllers;

import java.util.List;
import models.Empleado;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Xploit
 */
public class EmpleadoControllerTest {
    
    public EmpleadoControllerTest() {
    }
    
  
    @Test
    public void testAgregarEmpleado() {
        System.out.println("agregarEmpleado");
        EmpleadoController instance = new EmpleadoController();
        Empleado e = new Empleado(1, "Alejo", "Permanente", 2500.0, 85);
        
        instance.agregarEmpleado(e);
        
        // Verificamos que la lista tenga 1 elemento
        assertEquals(1, instance.listarEmpleados().size());
        assertEquals("Alejo", instance.listarEmpleados().get(0).getNombre());
    }

    @Test
    public void testListarEmpleados() {
        System.out.println("listarEmpleados");
        EmpleadoController instance = new EmpleadoController();
        
        // Verificamos que al inicio la lista esté vacía (no nula)
        List<Empleado> result = instance.listarEmpleados();
        assertNotNull(result); // La lista debe existir
        assertEquals(0, result.size()); // Debe tener 0 elementos al empezar
        
        // Agregamos un empleado para ver si listar lo encuentra
        Empleado e = new Empleado(1, "Test", "Permanente", 1000.0, 100);
        instance.agregarEmpleado(e);
        
        // Ahora la lista debe tener 1 elemento
        assertEquals(1, instance.listarEmpleados().size());
    }


    @Test
    public void testActualizarEmpleado() {
        System.out.println("actualizarEmpleado");
        EmpleadoController instance = new EmpleadoController();
        // Primero agregamos uno
        instance.agregarEmpleado(new Empleado(1, "Juan", "Permanente", 1000.0, 50));
        
        // lo actualizamos
        boolean result = instance.actualizarEmpleado(1, "Juan Carlos", "Permanente", 1200.0, 90);
        
        assertTrue(result); // Debe devolver true
        assertEquals("Juan Carlos", instance.listarEmpleados().get(0).getNombre());
        assertEquals(1200.0, instance.listarEmpleados().get(0).getSalario(), 0.0);
    }

    
  @Test
    public void testEliminarEmpleado() {
        System.out.println("eliminarEmpleado");
        EmpleadoController instance = new EmpleadoController();
        instance.agregarEmpleado(new Empleado(1, "Test", "Temporal", 0.0, 10));
        
        boolean result = instance.eliminarEmpleado(1);
        
        assertTrue(result);
        assertEquals(0, instance.listarEmpleados().size());
    }
    
}
