package com.herramienta.modelo;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Herramienta {
	private int id;
	private String nombre;
	private double version;
	private Date fecha;
	private String comentario;
	

}
