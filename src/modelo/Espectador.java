package modelo;

import java.util.Objects;

public class Espectador extends Persona {

	private String nombre;
	private String apellido;
	private String tipoDocumento;
	private long numeroDocumento;
	private String nivelString;
	public Espectador(int idPersona, String movil, String mail, String nombre, String apellido, String tipoDocumento,
			long numeroDocumento, String nivelString) {
		super(idPersona, movil, mail);
		this.nombre = nombre;
		this.apellido = apellido;
		this.tipoDocumento = tipoDocumento;
		this.numeroDocumento = numeroDocumento;
		this.nivelString = nivelString;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public long getNumeroDocumento() {
		return numeroDocumento;
	}
	public void setNumeroDocumento(long numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	public String getNivelString() {
		return nivelString;
	}
	public void setNivelString(String nivelString) {
		this.nivelString = nivelString;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Espectador other = (Espectador) obj;
		return numeroDocumento == other.numeroDocumento && Objects.equals(tipoDocumento, other.tipoDocumento);
	}
	@Override
	public String toString() {
		return "Espectador ["+super.toString()+", nombre=" + nombre + ", apellido=" + apellido + ", tipoDocumento=" + tipoDocumento
				+ ", numeroDocumento=" + numeroDocumento + ", nivelString=" + nivelString + "]\n";
	}
	
	
	
	
	
}
