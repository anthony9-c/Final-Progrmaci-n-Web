package pe.panaservice.siga.config;
import pe.panaservice.siga.model.Categoria;
import pe.panaservice.siga.repository.CategoriaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DataInitializer {
 @Bean CommandLineRunner initCategorias(CategoriaRepository repo){return args -> {
  String[] nombres={"Herramientas","Materiales y repuestos","Consumibles","Materiales eléctricos","Productos de limpieza","EPP"};
  for(String n:nombres) if(repo.findAll().stream().noneMatch(c->c.getNombre().equals(n))){Categoria c=new Categoria();c.setNombre(n);repo.save(c);}
 };}
}
