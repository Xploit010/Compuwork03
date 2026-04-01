package models;

public class Empleado {

    private int id;
    private String nombre;
    private String tipo; 
    private double salario; 
    private int desempeño; 

    // Constructor 
    public Empleado(int id, String nombre, String tipo, double salario, int desempeño) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.salario = salario;
        this.desempeño = desempeño;
    }
    
    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getSalario() { return salario; }
    public int getDesempeño() { return desempeño; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setSalario(double salario) { this.salario = salario; }
    public void setDesempeño(int desempeño) { this.desempeño = desempeño; }
    
    public void mostrarInfo() {
        System.out.println("Empleado ID: " + id + " | Nombre: " + nombre +
                           " | Tipo: " + tipo + " | Salario: " + salario + " | Desempeño: " + desempeño);
    }
}