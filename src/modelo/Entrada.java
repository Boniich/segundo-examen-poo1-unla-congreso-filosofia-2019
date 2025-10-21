package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Entrada {

	private int idEntrada;
	private String cogIngreso;
	private LocalDate fechaCompra;
	private LocalTime horaCompra;
	private double precio;
	private Espectador espectador;
	private Conferencia conferencia;
	public Entrada(int idEntrada, String cogIngreso, LocalDate fechaCompra, LocalTime horaCompra, double precio,
			Espectador espectador, Conferencia conferencia) throws Exception {
		super();
		this.idEntrada = idEntrada;
		this.setCogIngreso(cogIngreso);
		this.fechaCompra = fechaCompra;
		this.horaCompra = horaCompra;
		this.precio = precio;
		this.espectador = espectador;
		this.conferencia = conferencia;
	}
	
	public int calcularDigitoVerificador(String codIngreso) {
		return Character.getNumericValue(codIngreso.charAt(6));
	}
	
	public boolean esCodIngresoValido(String codIngreso) {
		int suma = 0;
		for(int i = 0; i < codIngreso.length()-1;i++) {
			if(i >= 0 && i <=2) {
				suma += Character.getNumericValue(codIngreso.charAt(i))*2;
			}else {
				suma += Character.getNumericValue(codIngreso.charAt(i))*5;
			}
		}
		suma -= calcularDigitoVerificador(codIngreso); 
		return ((suma%10) == 0);
	}
	
	
	
	
	public int getIdEntrada() {
		return idEntrada;
	}
	public void setIdEntrada(int idEntrada) {
		this.idEntrada = idEntrada;
	}
	public String getCogIngreso() {
		return cogIngreso;
	}
	public void setCogIngreso(String cogIngreso) throws Exception {
		if(!esCodIngresoValido(cogIngreso)) throw new Exception("Error: El codigo es invalido");
		this.cogIngreso = cogIngreso;
	}
	public LocalDate getFechaCompra() {
		return fechaCompra;
	}
	public void setFechaCompra(LocalDate fechaCompra) {
		this.fechaCompra = fechaCompra;
	}
	public LocalTime getHoraCompra() {
		return horaCompra;
	}
	public void setHoraCompra(LocalTime horaCompra) {
		this.horaCompra = horaCompra;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public Espectador getEspectador() {
		return espectador;
	}
	public void setEspectador(Espectador espectador) {
		this.espectador = espectador;
	}
	public Conferencia getConferencia() {
		return conferencia;
	}
	public void setConferencia(Conferencia conferencia) {
		this.conferencia = conferencia;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Entrada other = (Entrada) obj;
		return Objects.equals(cogIngreso, other.cogIngreso);
	}
	@Override
	public String toString() {
		return "Entrada [idEntrada=" + idEntrada + ", cogIngreso=" + cogIngreso + ", fechaCompra=" + fechaCompra
				+ ", horaCompra=" + horaCompra + ", precio=" + precio + ", espectador=" + espectador.getNombre()+" "+espectador.getApellido() + ", conferencia="
				+ conferencia.getTitulo() + "]\n";
	}
	
	
}
