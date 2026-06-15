package ar.com.unpaz.service;

import java.util.HashMap;

import ar.com.unpaz.model.Reserva;

public interface Lectura {
	public HashMap<Integer, Reserva> leerArchivo();

}
