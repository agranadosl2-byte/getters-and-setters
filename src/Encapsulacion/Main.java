package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//PersonaEncapsulada
		PersonaEncapsulada persona1 = new PersonaEncapsulada("Alvaro", "García", 20);
        persona1.mostrar();

        PersonaEncapsulada persona2 = new PersonaEncapsulada("Gaby", "López", -5);
        persona2.mostrar();

        persona1.setEdad(21);
        System.out.println("Nueva edad actualizada: " + persona1.getEdad());
        persona1.mostrar();
        
        System.out.println("\n");
        
        //ProductoConValidaciones
        
        ProductoConValidaciones producto1 = new ProductoConValidaciones("PROD-01", "Monitor", 1200.50, 10);
        producto1.mostrar();

        producto1.vender(4);

        producto1.vender(10);

        ProductoConValidaciones producto2 = new ProductoConValidaciones("PROD-02", "Teclado", -150.0, -5);
        producto2.mostrar();
        
        System.out.println("\n");
        
        //CuentaConPin
        
        CuentaConPin miCuenta = new CuentaConPin("Alvaro", 2500.00, 1234);
        miCuenta.mostrarSaldo();

        miCuenta.retirar(500.00, 9999);

        miCuenta.retirar(500.00, 1234);

        miCuenta.mostrarSaldo();
        
        System.out.println("\n");
        
        //CursoYCalificaciones
        
        CursoYCalificaciones curso1 = new CursoYCalificaciones("Programación", 85, 90, 78);
        System.out.println("Curso: " + curso1.getNombreCurso());
        System.out.println("Promedio: " + curso1.promedio());
        System.out.println("Estado: " + curso1.estado());

        System.out.println("-------------------------");

        CursoYCalificaciones curso2 = new CursoYCalificaciones("Matemáticas", 50, 120, -10);
        System.out.println("Curso: " + curso2.getNombreCurso());
        System.out.println("Promedio: " + curso2.promedio());
        System.out.println("Estado: " + curso2.estado());
        
        System.out.println("\n");
        
        //EstudianteYBeca
        
        EstudianteYBeca estudiante1 = new EstudianteYBeca("0905-25-12852", "Alvaro", 92.5);
        System.out.println("Carnet: " + estudiante1.getCarnet());
        System.out.println("Estudiante: " + estudiante1.getNombre());
        System.out.println("Promedio: " + estudiante1.getPromedio());
        System.out.println("¿Aplica para beca?: " + estudiante1.esBecado());

        System.out.println("-------------------------");

        EstudianteYBeca estudiante2 = new EstudianteYBeca("0905-25-12855", "Carlos", 115);
        System.out.println("Carnet: " + estudiante2.getCarnet());
        System.out.println("Estudiante: " + estudiante2.getNombre());
        System.out.println("Promedio: " + estudiante2.getPromedio());
        System.out.println("¿Aplica para beca?: " + estudiante2.esBecado());
        
        System.out.println("\n");
        
        //TermometroInteligente
        
        Termometro termometro1 = new Termometro(25.0);
        System.out.println("Temperatura en Celsius: " + termometro1.getCelsius() + " °C");
        System.out.println("Temperatura en Fahrenheit: " + termometro1.getFahrenheit() + " °F");

        System.out.println("-------------------------");

        Termometro termometro2 = new Termometro(-300.0);
        System.out.println("Temperatura en Celsius: " + termometro2.getCelsius() + " °C");
        System.out.println("Temperatura en Fahrenheit: " + termometro2.getFahrenheit() + " °F");
        
        System.out.println("\n");
        
        //RelojConFormato
        
        Reloj reloj1 = new Reloj(8, 5, 9);
        System.out.println("Hora actual: " + reloj1.mostrarHora());

        System.out.println("-------------------------");

        Reloj reloj2 = new Reloj(25, -15, 70);
        System.out.println("Hora actual: " + reloj2.mostrarHora());
        
        System.out.println("\n");
        
        //ContactoConTelefono
        
        Contacto contacto1 = new Contacto("Alvaro", "35958518", "alvaro@correo.com");
        contacto1.mostrarContacto();

        System.out.println("-------------------------");

        Contacto contacto2 = new Contacto("Gaby", "51529537", "gabycorreo.com");
        contacto2.mostrarContacto();
        
        System.out.println("\n");
 
        //JuegoConPuntaje
        
        Juego jugador1 = new Juego("Shelly", 500, 500);
        jugador1.mostrarJugador();

        jugador1.actualizarPuntaje(750);
        jugador1.mostrarJugador();

        System.out.println("-------------------------");

        Juego jugador2 = new Juego("El Primo", -50, 100);
        jugador2.mostrarJugador();

        jugador2.actualizarPuntaje(120);
        jugador2.mostrarJugador();
        
        System.out.println("\n");
        
        //FacturaConTotal
        
        Factura factura1 = new Factura("FAC-001", "Laptop HP Victus", 1, 7500.00);
        factura1.mostrarFactura();

        System.out.println("-------------------------");

        Factura factura2 = new Factura("FAC-002", "Mouse Inalámbrico", -2, -150.00);
        factura2.mostrarFactura();
	}

}
