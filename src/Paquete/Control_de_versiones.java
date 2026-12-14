package Paquete;

import java.util.Scanner;

public class Control_de_versiones {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int numero = 0;
		
		System.out.println("Inicio del proyecto");
		System.out.println("Trabajando con Git");
		
		System.out.println("Introduce un numero: ");
		numero = teclado.nextInt();
		
		System.out.println("El numero que has introducido es: "+numero);
		
		teclado.close();
	}
}