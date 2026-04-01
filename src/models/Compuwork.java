package models;
import java.util.Scanner;
import views.PantallaPrincipal;

public class Compuwork {


    public static void main(String[] args) 
    {
        PantallaPrincipal pantalla = new PantallaPrincipal();
        pantalla.setVisible(true);
        Scanner sc = new Scanner(System.in);
        Empresa empresa = new Empresa("CompuWork");

        int opcion;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Crear departamento");
            System.out.println("2. Eliminar departamento");
            System.out.println("3. Crear empleado en un departamento");
            System.out.println("4. Actualizar empleado");
            System.out.println("5. Eliminar empleado");
            System.out.println("6. Mostrar departamentos");
            System.out.println("7. Reporte de desempeno");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            
            String entrada = sc.nextLine(); // leer siempre como texto          
            try 
            {
                opcion = Integer.parseInt(entrada); // convertir a numero 
            }
            catch (NumberFormatException e) 
            {
                System.out.println("Debes ingresar un numero del menu.");
                opcion = -1; // fuerza a repetir el menu
            }
                

            switch (opcion) {
                case 1:
                    // Crear departamento
                    // crea un objeto departamento y se agrega a la empresa
                    System.out.print("Nombre del departamento: ");
                    String nombreDep = sc.nextLine();
                    empresa.agregarDepartamento(new Departamento(nombreDep));
                    break;

                case 2:
                    // eliminar departamento
                    // se pide el nombre del departamento y se elimina de la empresa
                    System.out.print("Nombre del departamento a eliminar: ");
                    String depEliminar = sc.nextLine();
                    empresa.eliminarDepartamento(depEliminar);
                    break;

                case 3:
                    // crear empleado en un departamento
                    // se crea un objeto empleado y se agrega al departamento
                    System.out.print("Nombre del departamento: ");
                    String depAsignar = sc.nextLine();
                    for (Departamento d : empresa.getDepartamentos()) 
                    {
                    if (d.getNombre().equalsIgnoreCase(depAsignar))
                    {
                            
                        int id = -1;
                        boolean idValido = false;
                        while (!idValido)
                        {
                            System.out.println("ID: ");
                            String entradaID = sc.nextLine();        
                        
                        try 
                        {
                            id = Integer.parseInt(entradaID); // convertir a numero 
                            idValido = true; // si id es valido, salimos del bucle
                        }
                        catch (NumberFormatException e) 
                        {
                            System.out.println("Debes ingresar un ID valido.");
                        }
                    }   
                            System.out.print("Nombre: ");
                            String nombre = sc.nextLine();
                            
                            System.out.print("Tipo (Permanente/Temporal): ");
                            String tipo = sc.nextLine();
                            
                            int desempeño = -1;
                            boolean desempeñoValido = false;
                            while (!desempeñoValido) 
                            {
                                System.out.print("Desempeño (0-100): ");
                                String entradaDesempeño = sc.nextLine();
                                try 
                                {
                                    desempeño = Integer.parseInt(entradaDesempeño);
                                    desempeñoValido = true;
                                } catch (NumberFormatException e) 
                                {
                                    System.out.println("Debes ingresar un número válido para desempeño.");
                                }
                            }

                            Empleado nuevo;
                        if (tipo.equalsIgnoreCase("Permanente")) 
                        {
                        System.out.print("Salario: ");
                        double salario = Double.parseDouble(sc.nextLine());
                        
                        nuevo = new EmpleadoPermanente(id, nombre, desempeño, salario);
                        }
                        else 
                        {
                        System.out.print("Meses de contrato: ");
                        int mesesContrato = Integer.parseInt(sc.nextLine());
                        nuevo = new EmpleadoTemporal(id, nombre, desempeño, mesesContrato, 0.0);
                        }
                        d.agregarEmpleado(nuevo);
                        nuevo.mostrarInfo(); // imprime todos los datos en consola
                        }
                    }
                    break;
                        
                 

                case 4:
                    // acutalizar empleado
                    // Se pide el nombre del departamento y el ID del empleado.
                    // Si existe, se actualizan sus datos (nombre, tipo, desempeño).
                    System.out.print("Nombre del departamento: ");
                    String depUpdate = sc.nextLine();
                    for (Departamento d : empresa.getDepartamentos()) {
                        if (d.getNombre().equalsIgnoreCase(depUpdate)) {
                            System.out.print("ID del empleado a actualizar: ");
                            int idUpdate = sc.nextInt(); sc.nextLine();
                            for (Empleado e : d.getEmpleados()) {
                                if (e.getId() == idUpdate) {
                                    System.out.print("Nuevo nombre: ");
                                    e.setNombre(sc.nextLine());
                                    System.out.print("Nuevo tipo: ");
                                    e.setTipo(sc.nextLine());
                                    System.out.print("Nuevo desempeño: ");
                                    e.setDesempeño(sc.nextInt()); sc.nextLine();
                                }
                            }
                        }
                    }
                    break;

                case 5:
                    // Eliminar empleado
                    System.out.print("Nombre del departamento: ");
                    String depDelete = sc.nextLine();
                    for (Departamento d : empresa.getDepartamentos()) {
                        if (d.getNombre().equalsIgnoreCase(depDelete)) {
                            System.out.print("ID del empleado a eliminar: ");
                            int idDelete = sc.nextInt(); sc.nextLine();
                            d.eliminarEmpleado(idDelete);
                        }
                    }
                    break;

                case 6:
                    // mostrar departamentos
                    empresa.mostrarDepartamentos();
                    break;

                case 7:
                    // Reporte de desempeño
                    System.out.print("Nombre del departamento: ");
                    String depReporte = sc.nextLine();
                    for (Departamento d : empresa.getDepartamentos()) {
                        if (d.getNombre().equalsIgnoreCase(depReporte)) {
                            Reporte.generarReporteDepartamento(d);
                        }
                    }
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }
}

    
    
