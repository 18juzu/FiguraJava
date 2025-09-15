package org.example;

public class Cuadro implements Figura {
    private double lado;

    public Cuadro(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}