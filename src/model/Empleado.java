package model;

// HERENCIA: Empleado EXTENDS Persona
public class Empleado extends Persona {
    // Atributos adicionales
    private String cargo;
    private double sueldoBase;

    // Constructor: llama al constructor de Persona con super()
    public Empleado(String rut, String nombre, String telefono, String email,
                    Direccion direccion, String cargo, double sueldoBase) {
        super(rut, nombre, telefono, email, direccion);  // llama al constructor de Persona
        this.cargo = cargo;
        this.sueldoBase = sueldoBase;
    }

    // Getters y Setters
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    // toString sobreescrito
    @Override
    public String toString() {
        return "Empleado{" +
                "rut='" + getRut() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", direccion=" + getDireccion() +
                ", cargo='" + cargo + '\'' +
                ", sueldoBase=" + sueldoBase +
                '}';
    }
}