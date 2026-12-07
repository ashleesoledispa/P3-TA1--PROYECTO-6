package ec.edu.udla.plataforma.modelo;

import java.time.*;

import jakarta.persistence.*;

import org.openxava.annotations.*;
import org.openxava.model.*;

import lombok.*;

/**
 * Notificación enviada a un usuario (servicio de notificaciones, RF04).
 * El pedido es opcional: hay avisos que no dependen de un pedido.
 */
@Entity @Getter @Setter
@View(members="usuario; pedido; canal, fechaEnvio; leida; mensaje")
@Tab(properties="fechaEnvio, usuario.nombre, pedido.codigo, canal, leida", defaultOrder="${fechaEnvio} desc")
public class Notificacion extends Identifiable {

	@ManyToOne(fetch=FetchType.LAZY, optional=false)
	@DescriptionsList(descriptionProperties="nombre, email")
	Usuario usuario;

	@ManyToOne(fetch=FetchType.LAZY)
	@DescriptionsList(descriptionProperties="codigo")
	Pedido pedido;

	@Enumerated(EnumType.STRING) @Column(length=10) @Required
	CanalNotificacion canal;

	@Required
	LocalDateTime fechaEnvio;

	boolean leida;

	@Column(length=500) @Required @TextArea
	String mensaje;

}
