package ec.edu.udla.plataforma.modelo;

import java.math.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import org.openxava.annotations.*;

import lombok.*;

/**
 * Línea de un pedido. No existe fuera de su pedido, por eso es incrustable.
 */
@Embeddable @Getter @Setter
public class DetallePedido {

	@Column(length=60) @Required
	String descripcion;

	@Column(length=4) @Min(value=1, message="{cantidad_minima}")
	int cantidad;

	@Money @Required @DecimalMin(value="0.01", message="{importe_minimo}")
	BigDecimal precioUnitario;

	@Money @Depends("cantidad, precioUnitario")
	public BigDecimal getImporte() {
		if (precioUnitario == null) return BigDecimal.ZERO;
		return precioUnitario.multiply(new BigDecimal(cantidad));
	}

}
