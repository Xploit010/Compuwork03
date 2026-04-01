package models;

public class EmpleadoTemporal extends Empleado {
    private int mesesContrato;

    // Agregamos double salario al constructor para poder pasárselo al padre
    public EmpleadoTemporal(int id, String nombre, int desempeño, int mesesContrato, double salario) {
        super(id, nombre, "Temporal", salario, desempeño);
        this.mesesContrato = mesesContrato;
    }

    public int getMesesContrato() { 
        return mesesContrato; 
    }
    
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println(" - Contrato: " + mesesContrato + " meses");
    }
}