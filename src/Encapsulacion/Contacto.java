package Encapsulacion;

public class Contacto {

    private String nombre;
    private String telefono;
    private String email;

    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        setTelefono(telefono);
        setEmail(email);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono.length() == 8) {
            this.telefono = telefono;
        } else {
            System.out.println("Error: El teléfono debe tener exactamente 8 dígitos. Se asignará '00000000'.");
            this.telefono = "00000000";
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Error: El email debe contener el carácter '@'. Se asignará 'sin@correo.com'.");
            this.email = "sin@correo.com";
        }
    }

    public void mostrarContacto() {
        System.out.println("Nombre: " + nombre + " | Teléfono: " + telefono + " | Email: " + email);
    }
}