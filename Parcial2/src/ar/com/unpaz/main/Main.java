package ar.com.unpaz.main;

import java.util.HashMap;

import ar.com.unpaz.model.Reserva;
import ar.com.unpaz.serviceImpl.LecturaImpl;
import ar.com.unpaz.serviceImpl.ServiceImpl;

public class Main {

	public static void main(String[] args) {
		

		
		LecturaImpl lectura = new LecturaImpl();

		HashMap<Integer, Reserva> reserva = lectura.leerArchivo();

		ServiceImpl service = new ServiceImpl();
		System.out.println("");
		System.out.println("Mostrar todos:");
		System.out.println("");

		service.mostrarTodos(reserva);
		System.out.println("");
		System.out.println("Buscar por codigo:  2002");
		System.out.println("");
		service.buscarporCodigo(reserva, 2002);
		
		System.out.println("");
		System.out.println("Recaudacion Total");
		System.out.println("");
		
		service.recaudacionTotal(reserva);
		
		System.out.println("");
		System.out.println("Mayor Importe Final");
		System.out.println("");
		
		service.mayorImporteFinal(reserva);
		
		System.out.println("");
		System.out.println("Los premium cantidad:");

		
		service.existenPremium(reserva);

		
		System.out.println("");
		System.out.println("Mayor a 100000");
		System.out.println("");
		
		service.mayorA100000(reserva);
		
		System.out.println("");
		System.out.println("Promedio Importe Final: ");
		
		service.promedio(reserva);
		
		System.out.println("");
		System.out.println("Clientes con servicio premium: ");
		
		service.nombresClientesPremium(reserva);
		
		System.out.println("");
		System.out.println("ordenados : ");
		
		service.mayorAMenor(reserva);
		
		
		
		
		
		
		

		}

		
		

	}


