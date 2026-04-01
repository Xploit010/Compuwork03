package models;

public class EmpleadoPermanente extends Empleado {


    public EmpleadoPermanente(int id, String nombre, int desempeño, double salario) {
        super(id, nombre, "Permanente", salario, desempeño); 
    }

    @Override
    public double getSalario() {
        return super.getSalario();
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
    }
}