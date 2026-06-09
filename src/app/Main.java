package app;

import model.Direccion;
import model.Persona;
import model.Empleado;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA LLANQUIHUE TOUR ===\n");

        // 1. Crear direcciones (objetos independientes)
        Direccion direccionCliente1 = new Direccion("Vicente Pérez Rosales", "123", "Llanquihue", "Los Lagos");
        Direccion direccionCliente2 = new Direccion("Costanera", "456", "Puerto Varas", "Los Lagos");
        Direccion direccionGuia = new Direccion("Del Salvador", "789", "Frutillar", "Los Lagos");

        // 2. Crear personas (clientes)
        Persona cliente1 = new Persona("12.345.678-9", "Ana González", "+56912345678", "ana.gonzalez@email.com", direccionCliente1);
        Persona cliente2 = new Persona("98.765.432-1", "Carlos Muñoz", "+56987654321", "carlos.munoz@email.com", direccionCliente2);

        // 3. Crear empleado (guía turístico)
        Empleado guia = new Empleado("11.111.111-1", "Laura Torres", "+56911111111",
                "laura.torres@llanquihuetour.cl", direccionGuia, "Guía Turístico", 750000.0);

        // 4. Mostrar resultados por consola
        System.out.println("--- CLIENTES REGISTRADOS ---");
        System.out.println(cliente1.toString());
        System.out.println();
        System.out.println(cliente2.toString());
        System.out.println();

        System.out.println("--- PERSONAL DE LA AGENCIA ---");
        System.out.println(guia.toString());
    }
}
