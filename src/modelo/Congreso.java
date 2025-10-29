package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Congreso {

	private List<Persona> lstPersonas;
	private List<Conferencia> lstConferencias;
	private List<Entrada> lstEntradas;

	public Congreso() {
		this.lstConferencias = new ArrayList<Conferencia>();
		this.lstPersonas = new ArrayList<Persona>();
		this.lstEntradas = new ArrayList<Entrada>();
	}

	public List<Auspiciante> traerAuspiciante() {
		List<Auspiciante> auspiciantes = new ArrayList<Auspiciante>();

		for (Persona p : lstPersonas) {
			if (p instanceof Auspiciante) {
				auspiciantes.add((Auspiciante) p);
			}
		}
		return auspiciantes;
	}

	public Auspiciante traerAuspiciante(String cuil) {
		List<Auspiciante> auspiciantes = this.traerAuspiciante();
		Auspiciante a = null;
		int i = 0;
		while (a == null && i < auspiciantes.size()) {
			if (auspiciantes.get(i).getCuit().equals(cuil)) {
				a = auspiciantes.get(i);
			}
			i++;
		}
		return a;
	}

	public boolean agregarAuspiciante(String movil, String mail, String razonSocial, String cuil, double montoAportado)
			throws Exception {
		if (traerAuspiciante(cuil) != null)
			throw new Exception("Error: El auspiciante ya esta registrado");

		int id = 1;
		if (!lstPersonas.isEmpty())
			id = lstPersonas.get(lstPersonas.size() - 1).getIdPersona() + 1;
		return lstPersonas.add(new Auspiciante(id, movil, mail, razonSocial, cuil, montoAportado));
	}

	public List<Espectador> traerEspectador() {
		List<Espectador> espectadores = new ArrayList<Espectador>();

		for (Persona p : lstPersonas) {
			if (p instanceof Espectador) {
				espectadores.add((Espectador) p);
			}
		}
		return espectadores;
	}

	public Espectador traerEspectador(long nroDocumento) {
		List<Espectador> espectadores = this.traerEspectador();
		Espectador e = null;
		int i = 0;
		while (e == null && i < espectadores.size()) {
			if (espectadores.get(i).getNumeroDocumento() == nroDocumento) {
				e = espectadores.get(i);
			}
			i++;
		}
		return e;
	}

	public boolean agregarEspectador(String movil, String mail, String nombre, String apellido, String tipoDocumento,
			long nroDocumento, String nivelEstudio) {
		int id = 1;
		if (!lstPersonas.isEmpty())
			id = lstPersonas.get(lstPersonas.size() - 1).getIdPersona() + 1;
		return lstPersonas
				.add(new Espectador(id, movil, mail, nombre, apellido, tipoDocumento, nroDocumento, nivelEstudio));
	}

	public boolean agregarConferencia(String titulo, LocalDate dia, double costo) {
		int id = 1;
		if (!lstConferencias.isEmpty())
			id = lstConferencias.get(lstConferencias.size() - 1).getIdConferencia() + 1;
		return lstConferencias.add(new Conferencia(id, titulo, dia, costo));
	}

	public Conferencia traerConferencia(int id) {
		Conferencia c = null;
		int i = 0;
		while (c == null && i < lstConferencias.size()) {
			if (lstConferencias.get(i).getIdConferencia() == id) {
				c = lstConferencias.get(i);
			}
			i++;
		}
		return c;
	}

	public boolean agregarEntrada(String codIngreso, double precio, Espectador espectador, Conferencia conferencia)
			throws Exception {
		int id = 1;
		if (!lstEntradas.isEmpty())
			id = lstEntradas.get(lstEntradas.size() - 1).getIdEntrada() + 1;
		return lstEntradas
				.add(new Entrada(id, codIngreso, LocalDate.now(), LocalTime.now(), precio, espectador, conferencia));
	}

	public List<Conferencia> traerConferencia(LocalDate dia) {
		List<Conferencia> conferencias = new ArrayList<Conferencia>();

		for (Conferencia c : lstConferencias) {
			if (c.getDia().equals(dia)) {
				conferencias.add(c);
			}
		}
		return conferencias;
	}
	

	public List<Entrada> traerEntrada(LocalDate dia) {
		List<Conferencia> conferenciasDia = this.traerConferencia(dia);
		List<Entrada> entradasDia = new ArrayList<Entrada>();
		for(Conferencia c : conferenciasDia) {
			for(Entrada d: lstEntradas) {
				if(c.equals(d.getConferencia())){
					entradasDia.add(d);
				}
			}
		}
	
		return entradasDia;
	}
	
	//Otro enfoque, mismo metodo.
	public List<Entrada> traerEntrada2(LocalDate dia) {
		List<Conferencia> conferenciasDia = this.traerConferencia(dia);
		List<Entrada> entradasDia = new ArrayList<Entrada>();
		int i = 0;
		boolean encontrado = false;
		for(Entrada d: lstEntradas) {
			while(i < conferenciasDia.size() && !encontrado) {
				if(conferenciasDia.get(i).equals(d.getConferencia())) {
					entradasDia.add(d);
					encontrado = true;
				}
				i++;
			}
			encontrado = false;
			i = 0;
		}
		
	
		return entradasDia;
	}
	
	
	
	public double calcularBalance(LocalDate dia) {
		List<Conferencia> conferenciasDia = this.traerConferencia(dia);
		List<Entrada> entradasDia = this.traerEntrada(dia);
		
		double ventas = 0;
		for(Entrada e: entradasDia) {
			ventas += e.getPrecio();
		}
		double costoReal = 0;
		for(Conferencia c: conferenciasDia) {
			costoReal += c.calcularCostoReal();
		}
		
		return (ventas-costoReal);
	}

	public List<Persona> getLstPersonas() {
		return lstPersonas;
	}

	public void setLstPersonas(List<Persona> lstPersonas) {
		this.lstPersonas = lstPersonas;
	}

	public List<Conferencia> getLstConferencias() {
		return lstConferencias;
	}

	public void setLstConferencias(List<Conferencia> lstConferencias) {
		this.lstConferencias = lstConferencias;
	}

	public List<Entrada> getLstEntradas() {
		return lstEntradas;
	}

	public void setLstEntradas(List<Entrada> lstEntradas) {
		this.lstEntradas = lstEntradas;
	}

}
