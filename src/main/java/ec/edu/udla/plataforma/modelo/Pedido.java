package ec.edu.udla.plataforma.modelo;

import java.math.*;
import java.time.*;
import java.util.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import org.openxava.annotations.*;
import org.openxava.calculators.*;
import org.openxava.model.*;

import lombok.*;

/**
 * Pedido (servicio de pedidos, RF02). Entidad central del modelo.
 */
@Entity @Getter @Setter
@Table(uniqueConstraints=@UniqueConstraint(name="pedido_codigo_unico", columnNames="codigo"))
@View(members=
	"codigo, fecha, estado;" +
	"usuario;" +
	"detalle { detalles }" +
	"pagos { pagos }" +
	"seguimiento { ubicaciones }" +
	"sincronizacion { marcaLamport; relojVectorial }"
)
@View(name="Resumen", members="codigo, fecha, estado")
@Tab(properties="codigo, fecha, usuario.nombre, estado, total", defaultOrder="${fecha} desc, ${codigo} desc")
public class Pedido extends Identifiable {

	@Column(length=10) @Required
	String codigo;

	@Required @DefaultValueCalculator(CurrentLocalDateCalculator.class)
	LocalDate fecha;

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@DescriptionsList(descriptionProperties="nombre, email")
	Usuario usuario;

	@Enumerated(EnumType.STRING) @Column(length=15) @Required
	EstadoPedido estado;

	@ElementCollection @Size(min=1)
	@ListProperties("descripcion, cantidad, precioUnitario, importe[pedido.total]")
	Collection<DetallePedido> detalles;

	@OneToMany(mappedBy="pedido")
	@ListProperties("fecha, metodo, estado, monto")
	Collection<Pago> pagos;

	@OneToMany(mappedBy="pedido")
	@ListProperties("registradaEn, direccion, coordenadas")
	Collection<Ubicacion> ubicaciones;

	/** Marca de Lamport del último evento. La asigna el servicio, no el usuario. */
	@Column(length=12) @ReadOnly
	long marcaLamport;

	/** Reloj vectorial del registro, en JSON. Lo asigna el servicio, no el usuario. */
	@Column(length=200) @ReadOnly
	String relojVectorial;

	@Money
	public BigDecimal getTotal() {
		if (detalles == null) return BigDecimal.ZERO;
		return detalles.stream().map(DetallePedido::getImporte).reduce(BigDecimal.ZERO, BigDecimal::add);
	}

}
