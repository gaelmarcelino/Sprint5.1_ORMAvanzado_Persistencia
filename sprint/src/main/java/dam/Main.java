package dam;
import dam.modelo.*;
import dam.dao.LoteDAO;
import dam.util.HibernateUtil;
import java.time.LocalDate;
import java.util.UUID;
public class Main {
 public static void main(String[] args){
  try(HibernateUtil h=new HibernateUtil()){
   String sufijo=UUID.randomUUID().toString().substring(0,8);
   Long[] ids=h.transaccion(s->{
    System.out.println("=== PASO 1: Persistencia en cascada ===");
    ExpedicionEnvio e=new ExpedicionEnvio("EXP-"+sufijo,"Alemania",LocalDate.now().plusDays(5),"PENDIENTE");
    LoteFabricacion a=new LoteFabricacion("L1-"+sufijo,"SENSOR",100,"APTO");
    LoteFabricacion b=new LoteFabricacion("L2-"+sufijo,"ARNES",50,"APTO");
    e.agregarLote(a);e.agregarLote(b);s.persist(e);s.flush();
    return new Long[]{e.getId(),a.getId(),b.getId()};
   });
   h.transaccion(s->{
    LoteFabricacion l=s.find(LoteFabricacion.class,ids[1]);
    System.out.println("=== PASO 2A: Dirty checking: 100 -> 150 ===");
    l.setCantidad(150);s.flush();
    System.out.println("=== PASO 2B: Mismo valor: no se espera UPDATE ===");
    l.setCantidad(150);s.flush();return null;
   });
   h.transaccion(s->{
    System.out.println("=== PASO 2C: orphanRemoval ===");
    ExpedicionEnvio e=s.find(ExpedicionEnvio.class,ids[0]);
    LoteFabricacion b=s.find(LoteFabricacion.class,ids[2]);
    e.retirarLote(b);s.flush();return null;
   });
   h.transaccion(s->{if(s.find(LoteFabricacion.class,ids[2])!=null)throw new IllegalStateException("No se elimino el lote");return null;});
   LoteFabricacion detached=h.transaccion(s->s.find(LoteFabricacion.class,ids[1]));
   detached.setCantidad(200);
   h.transaccion(s->{
    System.out.println("=== PASO 2D: Detached + merge ===");
    LoteFabricacion gestionado=s.merge(detached);s.flush();
    System.out.println("Gestionado: "+s.contains(gestionado)+"; original: "+s.contains(detached));return null;
   });
   h.transaccion(s->{
    if(s.find(LoteFabricacion.class,ids[1]).getCantidad()!=200)throw new IllegalStateException("Merge incorrecto");
    LoteDAO dao=new LoteDAO();
    System.out.println("=== PASO 3: Criteria API ===");
    System.out.println("Sin filtros:");dao.buscar(s,null,null,null).forEach(System.out::println);
    System.out.println("Con filtros:");dao.buscar(s,"SENSOR",150,"Alemania").forEach(System.out::println);
    System.out.println("Sin coincidencias:");System.out.println(dao.buscar(s,"INEXISTENTE",null,"").size());return null;
   });
  }
 }
}
