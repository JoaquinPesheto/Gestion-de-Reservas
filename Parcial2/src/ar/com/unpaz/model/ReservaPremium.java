package ar.com.unpaz.model;

public class ReservaPremium extends Reserva{
	
	protected String servicioExtra;
	

	public ReservaPremium(String tipo, int codigo, String cliente, int cantidadNoches, double precioXnoche, String servicioExtra) {
		super(tipo, codigo, cliente, cantidadNoches, precioXnoche);
		this.servicioExtra = servicioExtra;

	}

	@Override
	public double calcularImporteFinal() {
		double importeFinal = cantidadNoches * precioXnoche;
		
		if(servicioExtra.equalsIgnoreCase("SPA")) {
			return importeFinal + 20000;
			} if(servicioExtra.equalsIgnoreCase("COCHERA")){
				return importeFinal + 10000;
			}
			else {
				return importeFinal;
			}
			
			


	}

	@Override
	public String toString() {
		return super.toString() + " servicioExtra: " + servicioExtra+ " ImporteFinal:" + calcularImporteFinal();
	}

	public String getServicioExtra() {
		return servicioExtra;
	}

	public void setServicioExtra(String servicioExtra) {
		this.servicioExtra = servicioExtra;
	}

}
