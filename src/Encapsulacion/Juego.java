package Encapsulacion;

public class Juego {

    private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public Juego(String nombre, int puntajeActual, int puntajeMaximo) {
        this.nombre = nombre;
        this.puntajeMaximo = puntajeMaximo;
        setPuntajeActual(puntajeActual);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntajeActual() {
        return puntajeActual;
    }

    public void setPuntajeActual(int puntajeActual) {
        if (puntajeActual >= 0) {
            this.puntajeActual = puntajeActual;
            if (this.puntajeActual > this.puntajeMaximo) {
                this.puntajeMaximo = this.puntajeActual;
            }
        } else {
            System.out.println("Error: El puntaje no puede ser negativo. Se asignará 0.");
            this.puntajeActual = 0;
        }
    }

    public int getPuntajeMaximo() {
        return puntajeMaximo;
    }

    public void setPuntajeMaximo(int puntajeMaximo) {
        this.puntajeMaximo = puntajeMaximo;
    }

    public void actualizarPuntaje(int nuevoPuntaje) {
        setPuntajeActual(nuevoPuntaje);
        System.out.println("Puntaje actualizado para " + nombre + ".");
    }

    public void mostrarJugador() {
        System.out.println("Jugador: " + nombre + " | Puntaje Actual: " + puntajeActual + " | Puntaje Máximo: " + puntajeMaximo);
    }
}
