package Encapsulacion;


public class ProductoConValidaciones {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public ProductoConValidaciones(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio debe ser mayor a 0.");
            this.precio = 1.0;
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: El stock no puede ser negativo.");
            this.stock = 0;
        }
    }

    public void vender(int cantidad) {
        if (cantidad > 0 && stock >= cantidad) {
            stock = stock - cantidad;
            System.out.println("Venta exitosa. Quedan " + stock + " unidades de " + nombre);
        } else {
            System.out.println("Error: Stock insuficiente para vender " + cantidad + " unidades de " + nombre);
        }
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            double cantidadDescuento = precio * (porcentaje / 100);
            precio = precio - cantidadDescuento; 
        } else {
            System.out.println("Porcentaje de descuento no válido para " + nombre);
        }
    }

    public void mostrar() {
        System.out.println("Código: " + codigo + " | Nombre: " + nombre + " | Precio: Q" + precio + " | Stock: " + stock);
    }
}