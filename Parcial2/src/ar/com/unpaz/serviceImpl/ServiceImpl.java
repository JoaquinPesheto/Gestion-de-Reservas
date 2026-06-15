package ar.com.unpaz.serviceImpl;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import ar.com.unpaz.model.Reserva;
import ar.com.unpaz.model.ReservaPremium;
import ar.com.unpaz.service.Service;

public class ServiceImpl implements Service {

    @Override
    public void mostrarTodos(HashMap<Integer, Reserva> reserva) {
 
    	    reserva.values().forEach(System.out::println);
    	}

	@Override
	public void buscarporCodigo(HashMap<Integer, Reserva> reserva, int codigo) {
		Reserva e = reserva.get(codigo);

		if(e != null) {
		System.out.println(e);
		} else {
		System.out.println("No fue encontradoo");}
		
	}

	@Override
	public void recaudacionTotal(HashMap<Integer, Reserva> reserva) {
		reserva.values().stream().mapToDouble(Reserva::calcularImporteFinal)
        .sum();
		
	}

	@Override
	public void mayorImporteFinal(HashMap<Integer, Reserva> reserva) {
		reserva.values().stream().max(Comparator.comparingDouble(Reserva::calcularImporteFinal))
		.ifPresent(System.out::println);
		
	}

	@Override
	public void existenPremium(HashMap<Integer, Reserva> reserva) {
		long cantidad =
				reserva.values().stream().filter(e -> e instanceof ReservaPremium)
				.count();

				System.out.println(cantidad);
		
	}

	@Override
	public void mayorA100000(HashMap<Integer, Reserva> reserva) {
		reserva.values().stream().filter(e -> e.calcularImporteFinal() > 100000).forEach(System.out::println);
		
	}

	@Override
	public void promedio(HashMap<Integer, Reserva> reserva) {
		double promedio =
				reserva.values()
				.stream().filter(e -> e.calcularImporteFinal() >0).mapToDouble(Reserva::calcularImporteFinal)
				.average()
				.orElse(0);

				System.out.println(promedio);
		
	}

	@Override
	public void nombresClientesPremium(HashMap<Integer, Reserva> reserva) {
		List<String> lista = reserva.values().stream().filter(e -> e instanceof ReservaPremium).map(Reserva::getCliente).collect(Collectors.toList());

				System.out.println(lista);
		
	}

	@Override
	public void mayorAMenor(HashMap<Integer, Reserva> reserva) {

		reserva.values().stream().sorted(Comparator.comparingDouble(Reserva::calcularImporteFinal).reversed()).map(Reserva::getCodigo).forEach(System.out::println);
		
	}
    }

	    
	

