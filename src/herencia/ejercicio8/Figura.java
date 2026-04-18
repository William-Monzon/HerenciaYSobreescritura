package herencia.ejercicio8;

public abstract class Figura { // Clase padre con modificador abstract para abstraer el método
	
	public abstract double calcularArea(); // Se abstrae el método con el modificador abstract
	
	/* La abstracción la utilice porque no todas las areas de las figuras utilizan la misma operacción, pero todas las figuras tienen un area.
	   Entonces solo abstraje el método y en las clases hijas sobreescribí el método para retornar el resultado de la formula del área que le 
	   corresponde a cada figura*/ 
}
