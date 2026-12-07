package ec.edu.udla.plataforma.modelo;

import java.time.*;

import jakarta.persistence.*;

import org.openxava.annotations.*;
import org.openxava.model.*;

import lombok.*;

/**
 * Punto de seguimiento de un pedido (servicio de geolocalización, RF05).
 */
@Entity @Getter @Setter
@View(members="pedido; registradaEn; direccion; coordenadas")
@Tab(properties="pedido.codigo, registradaEn, direccion, coordenadas", defaultOrder="${registradaEn} desc")
public class Ubicacion extends Identifiable {

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@DescriptionsList(descriptionProperties="codigo, usuario.nombre")
	Pedido pedido;

	@Required
	LocalDateTime registradaEn;

	@Column(length=120) @Required
	String direccion;

	@Column(length=50) @Coordinates
	String coordenadas;

}
