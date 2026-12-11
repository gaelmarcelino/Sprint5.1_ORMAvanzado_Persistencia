package dam.util;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.function.Function;
public class HibernateUtil implements AutoCloseable {
 private final SessionFactory factory=new Configuration().configure().buildSessionFactory();
 public <T> T transaccion(Function<Session,T> operacion){
  try(Session s=factory.openSession()){
   Transaction tx=s.beginTransaction();
   try{T resultado=operacion.apply(s);tx.commit();return resultado;}
   catch(RuntimeException e){if(tx.isActive())tx.rollback();throw e;}
  }
 }
 public void close(){factory.close();}
}
