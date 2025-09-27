package com.example.parcial2;

import com.example.parcial2.ayudas.EtipoSala;
import com.example.parcial2.dto.NuevaSalaDTO;
import com.example.parcial2.dto.NuevoCineDTO;
import com.example.parcial2.dto.NuevoDetalleDTO;
import com.example.parcial2.servicios.CineServicio;
import com.example.parcial2.servicios.DetalleCineNuevoServicio;
import com.example.parcial2.servicios.SalaServicio;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Parcial2Application {
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Parcial2Application.class, args);

		//PROFESOR.. ACA CONFIESO QUE TOCO PEDIR AYUDA A UN AMIGO IA
		//NO SUPE COMO EJECUTAR LOS INGRESOS DE DATOS
		//Obtener beans de los servicios
		CineServicio cineServicio = context.getBean(CineServicio.class);
		DetalleCineNuevoServicio detalleCineNuevoServicio = context.getBean(DetalleCineNuevoServicio.class);
		SalaServicio salaServicio = context.getBean(SalaServicio.class);

		// 1. Crear y guardar un cine
		NuevoCineDTO nuevoCine = new NuevoCineDTO();
		nuevoCine.setNombre("Cine Royal");
		nuevoCine.setNit("123456789");

		Cine cineGuardado = cineServicio.guadarCine(nuevoCine);
		Long cineId = cineGuardado.getId();
		System.out.println("✅ Cine guardado con ID: " + cineId);

		// 2. Crear y guardar detalle del cine con cineId
		NuevoDetalleDTO nuevoDetalle = new NuevoDetalleDTO();
		nuevoDetalle.setDireccion("Av. Siempre Viva 123");
		nuevoDetalle.setCiudad("Springfield");
		nuevoDetalle.setTelefono("555-1234");
		nuevoDetalle.setCineId(cineId);

		DetalleCine detalleGuardado = detalleCineNuevoServicio.guardarDetalle(nuevoDetalle);
		System.out.println("✅ DetalleCine guardado con ID: " + detalleGuardado.getId());

		// 3. Crear y guardar una sala asociada al mismo cine
		NuevaSalaDTO nuevaSala = new NuevaSalaDTO();
		nuevaSala.setNombre("Sala 1");
		nuevaSala.setCapacidad(100);
		nuevaSala.setTipo(EtipoSala.IMAX); // Asegúrate de que el enum esté bien definido
		nuevaSala.setCineId(cineId);

		Sala salaGuardada = salaServicio.guardarSala(nuevaSala);
		System.out.println("✅ Sala guardada con ID: " + salaGuardada.getId());
	}
}