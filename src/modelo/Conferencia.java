package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Conferencia {

	private int idConferencia;
	private String titulo;
	private LocalDate dia;
	private double costo;
	private List<Auspiciante> auspiciantes;
	
	public Conferencia(int idConferencia, String titulo, LocalDate dia, double costo) {
		super();
		this.idConferencia = idConferencia;
		this.titulo = titulo;
		this.dia = dia;
		this.costo = costo;
		this.auspiciantes = new ArrayList<Auspiciante>();
	}
	
	public boolean agregarAuspiciante(Auspiciante a) {
		return auspiciantes.add(a);
	}
	
	
	public double calcularCostoReal() {
		double totalAportado = 0;
		for(Auspiciante a : auspiciantes) {
			totalAportado += a.getMontoAportado();
		}
		return this.costo - totalAportado;
	}
	

	public int getIdConferencia() {
		return idConferencia;
	}

	public void setIdConferencia(int idConferencia) {
		this.idConferencia = idConferencia;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public LocalDate getDia() {
		return dia;
	}

	public void setDia(LocalDate dia) {
		this.dia = dia;
	}

	public double getCosto() {
		return costo;
	}

	public void setCosto(double costo) {
		this.costo = costo;
	}

	public List<Auspiciante> getAuspiciantes() {
		return auspiciantes;
	}

	public void setAuspiciantes(List<Auspiciante> auspiciantes) {
		this.auspiciantes = auspiciantes;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Conferencia other = (Conferencia) obj;
		return idConferencia == other.idConferencia;
	}

	@Override
	public String toString() {
		return "Conferencia [idConferencia=" + idConferencia + ", titulo=" + titulo + ", dia=" + dia + ", costo="
				+ costo + ", auspiciantes=\n" + auspiciantes + "]\n";
	}
	
	
	
	
	
	
	
}
