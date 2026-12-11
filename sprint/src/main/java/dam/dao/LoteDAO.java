package dam.dao;
import dam.modelo.*;
import org.hibernate.Session;
import jakarta.persistence.criteria.*;
import java.util.*;
public class LoteDAO {
 public List<LoteFabricacion> buscar(Session s,String codigoComponente,Integer cantidadMinima,String destino){
  CriteriaBuilder cb=s.getCriteriaBuilder();
  CriteriaQuery<LoteFabricacion> consulta=cb.createQuery(LoteFabricacion.class);
  Root<LoteFabricacion> lote=consulta.from(LoteFabricacion.class);
  List<Predicate> filtros=new ArrayList<>();
  if(codigoComponente!=null&&!codigoComponente.isBlank()) filtros.add(cb.equal(lote.get("codigoComponente"),codigoComponente.trim()));
  if(cantidadMinima!=null) filtros.add(cb.ge(lote.<Integer>get("cantidad"),cantidadMinima));
  if(destino!=null&&!destino.isBlank()) filtros.add(cb.equal(lote.join("expedicion").get("destino"),destino.trim()));
  consulta.select(lote).where(filtros.toArray(new Predicate[0])).orderBy(cb.asc(lote.get("id")));
  return s.createQuery(consulta).getResultList();
 }
}
