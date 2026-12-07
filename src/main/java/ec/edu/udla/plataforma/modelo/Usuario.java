package ec.edu.udla.plataforma.modelo;

import java.util.*;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import org.openxava.annotations.*;
import org.openxava.calculators.*;
import org.openxava.model.*;

import lombok.*;

/**
 * Usuario de la plataforma (servicio de usuarios, RF01).
 *
 * La contraseña no se modela: la autenticación queda fuera de esta fase.
 */
@Entity @Getter @Setter
@Table(uniqueConstraints=@UniqueConstraint(name="usuario_email_unico", columnNames="email"))
@View(members=
	"nombre, rol;" +
	"email, telefono;" +
	"activo;" +
	"pedidos"
)
@Tab(properties="nombre, email, telefono, rol, activo", defaultOrder="${nombre} asc")
public class Usuario extends Identifiable {

	@Column(length=60) @Required
	String nombre;

	@Column(length=80) @Required @Email
	String email;

	@Column(length=15) @Telephone
	String telefono;

	@Enumerated(EnumType.STRING) @Column(length=15) @Required
	RolUsuario rol;

	@DefaultValueCalculator(TrueCalculator.class)
	boolean activo;

	@OneToMany(mappedBy="usuario") @ReadOnly
	@CollectionView("Resumen") // La vista por defecto de Pedido suma su detalle y OpenXava 8.0.2 falla al anidarla aquí
	@ListProperties("codigo, fecha, estado, total")
	Collection<Pedido> pedidos;

}
