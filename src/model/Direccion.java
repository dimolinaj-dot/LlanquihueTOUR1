package model;

public class Direccion {
    // Atributos privados (encapsulamiento)
    private String calle;
    private String numero;
    private String comuna;
    private String region;

    // Constructor con todos los parámetros
    public Direccion(String calle, String numero, String comuna, String region) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
        this.region = region;
    }

    // Getters y Setters (acceso controlado)
    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    // Método toString para mostrar información legible
    @Override
    public String toString() {
        return calle + " " + numero + ", " + comuna + ", " + region;
    }
}