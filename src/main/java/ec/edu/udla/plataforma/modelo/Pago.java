package ec.edu.udla.plataforma.modelo;

import java.math.*;
import java.time.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import org.openxava.annotations.*;
import org.openxava.calculators.*;
import org.openxava.model.*;

import lombok.*;

/**
 * Pago de un pedido (servicio de pagos, RF03).
 * Un pedido admite varios pagos para conservar los intentos rechazados.
 */
@Entity @Getter @Setter
@View(members="pedido; fecha, metodo; monto, estado; referencia")
@Tab(properties="pedido.codigo, fecha, metodo, monto, estado", defaultOrder="${fecha} desc")
public class Pago extends Identifiable {

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@DescriptionsList(descriptionProperties="codigo, usuario.nombre")
	Pedido pedido;

	@Required @DefaultValueCalculator(CurrentLocalDateCalculator.class)
	LocalDate fecha;

	@Money @Required @DecimalMin(value="0.01", message="{importe_minimo}")
	BigDecimal monto;

	@Enumerated(EnumType.STRING) @Column(length=15) @Required
	MetodoPago metodo;

	@Enumerated(EnumType.STRING) @Column(length=15) @Required
	EstadoPago estado;

	@Column(length=40)
	String referencia;

}
