package com.herramienta.test;

import java.sql.Date;

import com.herramienta.modelo.Herramienta;

public class TestearHerramientaLombok {
	
	public static void main(String[] args) {
		
		try {
			
			Herramienta herramienta = new Herramienta();
			
			//TESTEO METODOS SET
			herramienta.setId(100);
			herramienta.setNombre("HERRAMIENTA NUEVA 3");
			herramienta.setVersion(1);
			herramienta.setFecha(Date.valueOf("2016-12-12"));
			herramienta.setComentario("HERRAMIENTA 3 CON LOMBOK");
			
			//TESTEO METODOS GET
			System.out.println(herramienta.getId()+","+herramienta.getNombre()+","+herramienta.getVersion()+","+herramienta.getFecha()+","+herramienta.getComentario());
			
			//TESTEO TO STRING
			String herramientaDatos = herramienta.toString();
			System.out.println("TO STRING: "+herramientaDatos);
			
			//TESTEO DEL METODO CONSTRUCTOR CON ARGUMENTOS
			Herramienta h = new Herramienta(200,"HERRAMIENTA 3",1,(Date.valueOf("2016-12-12")),"HERRAMIENTA 3 CON LOMBOK");
			System.out.println(h.getId()+","+h.getNombre()+","+h.getVersion()+","+h.getFecha()+","+h.getComentario());
			
			//TESTEO PATRON DE DISEÑO BUILDER
			Herramienta h_2 = Herramienta.builder()
					.id(300)
					.nombre("HERRAMIENTA 4")
					.version(1)
					.fecha(Date.valueOf("2010-12-12"))
					.comentario("HERRAMIENTA 4 TESTEO LOMBOK")
					.build();
			System.out.println(h_2);
			
		} catch (Exception e) {
			System.out.println("Exception: "+e.getMessage());
			
		}
	}

}
