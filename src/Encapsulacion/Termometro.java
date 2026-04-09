package Encapsulacion;

public class Termometro {

    private double celsius;

    public Termometro(double celsius) {
        setCelsius(celsius);
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius >= -273.15) {
            this.celsius = celsius;
        } else {
            System.out.println("Error: La temperatura no puede ser menor al cero absoluto (-273.15 °C). Se establecerá en -273.15.");
            this.celsius = -273.15;
        }
    }

    public double getFahrenheit() {
        return (celsius * 9.0 / 5.0) + 32;
    }
}
