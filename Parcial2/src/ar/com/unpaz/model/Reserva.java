package ar.com.unpaz.model;

public abstract class Reserva {
	protected String tipo;
	protected int codigo;
	protected String cliente;
	protected int cantidadNoches;
	protected double precioXnoche;
	
	
	
	
	
	
	public Reserva(String tipo, int codigo, String cliente, int cantidadNoches, double precioXnoche) {
		super();
		this.tipo = tipo;
		this.codigo = codigo;
		this.cliente = cliente;
		this.cantidadNoches = cantidadNoches;
		this.precioXnoche = precioXnoche;
	}
	
	
	
	
	public abstract double calcularImporteFinal();
	
	
	@Override
	public String toString() {
		return "tipo: " + tipo + " codigo: " + codigo + " cliente: " + cliente + " cantidadNoches: "
				+ cantidadNoches + " precioXnoche: " + precioXnoche;
	}





	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public int getCantidadNoches() {
		return cantidadNoches;
	}
	public void setCantidadNoches(int cantidadNoches) {
		this.cantidadNoches = cantidadNoches;
	}
	public double getPrecioXnoche() {
		return precioXnoche;
	}
	public void setPrecioXnoche(double precioXnoche) {
		this.precioXnoche = precioXnoche;
	}
	
	
	

}
