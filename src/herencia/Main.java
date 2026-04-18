package herencia;

import java.time.LocalDate;
import java.util.Scanner;
import herencia.ejercicio1.Docente;
import herencia.ejercicio1.Estudiante;
import herencia.ejercicio10.Cliente;
import herencia.ejercicio10.FacturaContado;
import herencia.ejercicio10.FacturaCredito;
import herencia.ejercicio2.CuentaCorriente;
import herencia.ejercicio3.ProductoPerecedero;
import herencia.ejercicio4.Bus;
import herencia.ejercicio5.Gerente;
import herencia.ejercicio6.Perro;
import herencia.ejercicio7.Moto;
import herencia.ejercicio8.Circulo;
import herencia.ejercicio8.Rectangulo;
import herencia.ejercicio9.LibroDigital;

public class Main {
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
		int opcion;
		do {
			System.out.println("---Herencia---");
			System.out.println("1. Ejercicio 1");
			System.out.println("2. Ejercicio 2");
			System.out.println("3. Ejercicio 3");
			System.out.println("4. Ejercicio 4");
			System.out.println("5. Ejercicio 5");
			System.out.println("6. Ejercicio 6");
			System.out.println("7. Ejercicio 7");
			System.out.println("8. Ejercicio 8");
			System.out.println("9. Ejercicio 9");
			System.out.println("10. Ejercicio 10");
			System.out.println("11. Salir");
			opcion = pedirEntero("Ingrese la opción: ");
			sc.nextLine();
			pausar();
			switch(opcion) {
			case 1: 
				ejercicio1();
				pausar();
				break;
			case 2:
				ejercicio2();
				pausar();
				break;
			case 3: 
				ejercicio3();
				pausar();
				break;
			case 4: 
				ejercicio4();
				pausar();
				break;
			case 5: 
				ejercicio5();
				pausar();
				break;
			case 6:
				ejercicio6();
				pausar();
				break;
			case 7: 
				ejercicio7();
				pausar();
				break;
			case 8: 
				ejercicio8();
				pausar();
				break;
			case 9: 
				ejercicio9();
				pausar();
				break;
			case 10: 
				ejercicio10();
				pausar();
				break;
			case 11:
				System.out.println("Salir");
				break;
			default: System.out.println("Usted ingreso una opción inválida!");
			}
		}while(opcion!=8);	
	}
	public static int pedirEntero(String mensaje) {
		System.out.print(mensaje);
		return sc.nextInt();
	}
	public static void pausar() {
		System.out.println("\nPresione Enter para continuar...");
		sc.nextLine();
	}
	// Persona, Docente, Estudiante
	public static void ejercicio1() {
		Docente docente = new Docente("Francisco Gónzalez", 39, "Cálculo");
		Estudiante estudiante = new Estudiante("Carlos Blanco", 23, "0905-25-4224");
		
		docente.mostrar();
		estudiante.mostrar();
	}
	// Cuenta y CuentaCorriente
	public static void ejercicio2() {
		CuentaCorriente cuenta = new CuentaCorriente(2000.00, 100.00);
		System.out.println("Saldo: Q" + cuenta.getSaldo());
		cuenta.retirar(200.00);
		System.out.println("Saldo: Q" + cuenta.getSaldo());
		cuenta.depositar(500.00);
		System.out.println("Saldo: Q" + cuenta.getSaldo());
	}
	// Producto y Producto Perecedero
	public static void ejercicio3() {
		LocalDate fecha = LocalDate.of(2026, 4, 29); // Ingreso la fecha de vencimiento, LocalDate ya viene con el formato YYYY/MM//DD
		ProductoPerecedero producto = new ProductoPerecedero(302, "Cereal", 9.00, 10, fecha );
		System.out.println("El " + producto.getNombre() + " está vencido: " + producto.estaVencido());
	}
	// Transporte y Bus
	public static void ejercicio4() {
		Bus bus = new Bus(50, "Cuilapa");
		bus.descripcion();
	}
	// Empleado y Gerente
	public static void ejercicio5() {
		Gerente gerente = new Gerente("Juan Sandoval", 8000.00, 1600.00);
		System.out.println("El salario total de " + gerente.getNombre() + " es Q" + gerente.calcularsalario());
	}
	// Animal y Perro
	public static void ejercicio6() {
		Perro perro = new Perro("Tommy");
		
		perro.setRaza("Pastor Aleman");
		System.out.print("El animal " + perro.getNombre() + " de raza " + perro.getRaza() + " hace: ");
		perro.hacerSonido();
	}
	// Vehículo y Moto
	public static void ejercicio7() {
		Moto moto = new Moto("Yamaha", 150, 600);
		moto.mostrarInfo();
	}
	// Figura y Rectángulo
	public static void ejercicio8() {
		Rectangulo rectangulo = new Rectangulo(6,9);
		Circulo circulo = new Circulo(3);
		
		System.out.println("El Rectangulo de base " + rectangulo.getBase() + " y altura " + rectangulo.getAltura() + 
				" tiene un área de " + rectangulo.calcularArea());
		System.out.println("El Círculo de radio " + circulo.getRadio() + " tiene un área de " + circulo.calcularArea());
	}
	// Libro y Libro Digital
	public static void ejercicio9() {
		LibroDigital libro = new LibroDigital("El señor Presidente","Miguel Angel Asturias", 16);
		libro.mostrarInfo();
	}
	// Sistema de facturación con herencia
	public static void ejercicio10() {
		Cliente cliente = new Cliente("Carlos Pérez", "3298523-1");
		FacturaContado facturacont = new FacturaContado(23, cliente, 2000.00, 300.00);
		FacturaCredito facturacred = new FacturaCredito(45, cliente, 6000.00, 1000.00, 12);
		facturacont.mostrarfactura();
		facturacred.mostrarfactura();
		try {
			facturacred.setTotal(-2200.00);
			facturacred.mostrarfactura();
		} catch(IllegalArgumentException e) {
		System.out.println(e.getMessage());
	}
	}
}

