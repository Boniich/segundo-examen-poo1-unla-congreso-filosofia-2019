package test;

import java.time.LocalDate;

import modelo.Congreso;

//Parcial 2019
//Realizado 17-10-2025
//Tiempo utilizado: 2:00
//Dificultades: metodo de validacion ( por error bobo)
//Nota estimada: 7

public class Test {

	public static void main(String[] args) {
		Congreso s = new Congreso();
		
		try {
			System.out.println("Test 1");
			s.agregarAuspiciante("1511111111", "unqui@edu.ar", "Universidad Nacional de Quilmes", "30-11111111-9", 2000.0);
			s.agregarAuspiciante("1522222222", "undav@edu.ar", "Universidad Nacional de Avellaneda", "30-22222222-9", 3000.0);
			s.agregarAuspiciante("1533333333", "unlz@edu.ar", "Universidad Nacional de Lomas", "30-33333333-9", 1000.0);
			s.agregarAuspiciante("1544444444", "utnavellaneda@edu.ar", "Universidad Tecnologica de avellanda", "30-44444444-9", 4000.0);
			System.out.println(s.traerAuspiciante());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 2");
			s.agregarAuspiciante("1544444444", "utnavellaneda@edu.ar", "Universidad Tecnologica de avellanda", "30-44444444-9", 4000.0);
			System.out.println(s.traerAuspiciante());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Test 3");
		s.agregarEspectador("15555555", "dperez@edu.com","Dario", "Perez", "DNI", 55555555, "Universitario");
		s.agregarEspectador("15666666", "dgonzales@edu.com","Diego", "Gonzales", "DNI", 66666666, "Universitario");
		s.agregarEspectador("15777777", "fmasriscano@edu.com","Franco", "Mariscano", "DNI", 77777777, "Postgrado");
		s.agregarEspectador("15888888", "cmadero@edu.com","Carolina", "Madero", "DNI", 88888888, "Postgrado");
		System.out.println(s.traerEspectador());
		
		
		System.out.println("Test 4");
		s.agregarConferencia("La BIGDATA en filosofia", LocalDate.of(2019, 10, 8), 12000.0);
		s.agregarConferencia("Ser o no ser en la era moderna", LocalDate.of(2019, 10, 8), 5000.0);
		s.agregarConferencia("El ABC de la filosofia", LocalDate.of(2019, 10, 9), 4000.0);
		
		s.traerConferencia(1).agregarAuspiciante(s.traerAuspiciante("30-11111111-9"));
		s.traerConferencia(1).agregarAuspiciante(s.traerAuspiciante("30-22222222-9"));
		
		s.traerConferencia(2).agregarAuspiciante(s.traerAuspiciante("30-33333333-9"));
		s.traerConferencia(3).agregarAuspiciante(s.traerAuspiciante("30-44444444-9"));
		System.out.println(s.getLstConferencias());
		
		try {
			System.out.println("Test 5");
			s.agregarEntrada("9561755", 500.00, s.traerEspectador(55555555), s.traerConferencia(1));
			s.agregarEntrada("8492747", 600.00, s.traerEspectador(55555555), s.traerConferencia(2));
			s.agregarEntrada("6472949", 900.00, s.traerEspectador(55555555), s.traerConferencia(3));
			s.agregarEntrada("2514741", 500.00, s.traerEspectador(66666666), s.traerConferencia(1));
			s.agregarEntrada("6738262", 600.00, s.traerEspectador(66666666), s.traerConferencia(2));
			s.agregarEntrada("8795638", 600.00, s.traerEspectador(77777777), s.traerConferencia(2));
			s.agregarEntrada("7462839", 600.00, s.traerEspectador(77777777), s.traerConferencia(3));
			s.agregarEntrada("6742459", 750.00, s.traerEspectador(77777777), s.traerConferencia(1));
			System.out.println(s.getLstEntradas());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		try {
			System.out.println("Test 6");
			s.agregarEntrada("2257435", 500.00, s.traerEspectador(55555555), s.traerConferencia(1));
			System.out.println(s.getLstEntradas());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("Test 7");
		System.out.println(s.traerEntrada(LocalDate.of(2019, 10, 8)));
		
		//Otro enfoque, mismo metodo.
		System.out.println("Test 7 - B");
		System.out.println(s.traerEntrada2(LocalDate.of(2019, 10, 8)));
		
		System.out.println("Test 8");
		System.out.println(s.traerConferencia(LocalDate.of(2019, 10, 9)));
		
		System.out.println("Test 9");
		System.out.println("Balance: "+s.calcularBalance(LocalDate.of(2019, 10, 8)));

	}

}
