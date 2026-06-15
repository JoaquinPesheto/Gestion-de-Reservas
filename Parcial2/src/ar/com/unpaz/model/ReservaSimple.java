package ar.com.unpaz.model;

public class ReservaSimple extends Reserva{

	public ReservaSimple(String tipo, int codigo, String cliente, int cantidadNoches, double precioXnoche) {
		super(tipo, codigo, cliente, cantidadNoches, precioXnoche);

	}

	@Override
	public double calcularImporteFinal() {
		double importeFinal = cantidadNoches * precioXnoche;
		return importeFinal;
	}

	@Override
	public String toString() {
		return super.toString() + " ImporteFinal:" + calcularImporteFinal();
	}
	
	

}
