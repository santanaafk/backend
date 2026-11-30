package br.com.findit.repository;
import br.com.findit.model.Item;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemRepository extends JpaRepository<Item,Long>{
  List<Item> findAllByOrderByCriadoEmDesc();
  List<Item> findByTituloContainingIgnoreCaseOrDescricaoContainingIgnoreCaseOrderByCriadoEmDesc(String titulo,String descricao);
  List<Item> findByAutor_IdOrderByCriadoEmDesc(Long autorId);
  List<Item> findByTipoAndDataOcorrenciaBetweenOrderByDataOcorrenciaDesc(String tipo,LocalDate inicio,LocalDate fim);
}
