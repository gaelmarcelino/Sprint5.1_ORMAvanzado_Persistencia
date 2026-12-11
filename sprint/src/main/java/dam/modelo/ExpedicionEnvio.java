package dam.modelo;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.*;
@Entity
@Table(name="expediciones")
public class ExpedicionEnvio {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, unique=true) private String codigo;
 @Column(nullable=false) private String destino;
 private LocalDate fechaPrevista;
 private String estado;
 @OneToMany(mappedBy="expedicion", cascade={CascadeType.PERSIST,CascadeType.MERGE}, orphanRemoval=true)
 private List<LoteFabricacion> lotes=new ArrayList<>();
 protected ExpedicionEnvio() {}
 public ExpedicionEnvio(String codigo,String destino,LocalDate fechaPrevista,String estado){this.codigo=codigo;this.destino=destino;this.fechaPrevista=fechaPrevista;this.estado=estado;}
 public Long getId(){return id;}
 public String getDestino(){return destino;}
 public List<LoteFabricacion> getLotes(){return Collections.unmodifiableList(lotes);}
 public void agregarLote(LoteFabricacion lote){lotes.add(lote);lote.setExpedicion(this);}
 public void retirarLote(LoteFabricacion lote){if(lotes.remove(lote)) lote.setExpedicion(null);}
}
