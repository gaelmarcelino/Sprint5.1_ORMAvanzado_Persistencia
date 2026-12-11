package dam.modelo;
import jakarta.persistence.*;
@Entity
@Table(name="lotes")
public class LoteFabricacion {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String codigo;
 @Column(nullable=false) private String codigoComponente;
 private int cantidad;
 private String estadoCalidad;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="expedicion_id",nullable=false) private ExpedicionEnvio expedicion;
 protected LoteFabricacion(){}
 public LoteFabricacion(String codigo,String codigoComponente,int cantidad,String estadoCalidad){this.codigo=codigo;this.codigoComponente=codigoComponente;this.cantidad=cantidad;this.estadoCalidad=estadoCalidad;}
 public Long getId(){return id;}
 public int getCantidad(){return cantidad;}
 public void setCantidad(int cantidad){if(cantidad<0) throw new IllegalArgumentException("Cantidad negativa");this.cantidad=cantidad;}
 public void setEstadoCalidad(String estado){this.estadoCalidad=estado;}
 public void setExpedicion(ExpedicionEnvio expedicion){this.expedicion=expedicion;}
 @Override public String toString(){return codigo+" | "+codigoComponente+" | "+cantidad+" unidades | "+estadoCalidad;}
}
