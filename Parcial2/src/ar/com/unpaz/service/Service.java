package ar.com.unpaz.service;

import java.util.HashMap;

import ar.com.unpaz.model.Reserva;

public interface Service {
	void mostrarTodos(HashMap<Integer, Reserva> reserva);
	void buscarporCodigo(HashMap<Integer, Reserva> reserva,int codigo);
	void recaudacionTotal(HashMap<Integer, Reserva> reserva);
	void mayorImporteFinal(HashMap<Integer, Reserva> reserva);
	void existenPremium(HashMap<Integer, Reserva> reserva);
	void mayorA100000(HashMap<Integer, Reserva> reserva);
	void promedio(HashMap<Integer, Reserva> reserva);
	void nombresClientesPremium(HashMap<Integer, Reserva> reserva);
	void mayorAMenor(HashMap<Integer, Reserva> reserva);
	


}

