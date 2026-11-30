package br.com.findit.repository;
import br.com.findit.model.Solicitacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SolicitacaoRepository extends JpaRepository<Solicitacao,Long>{
  boolean existsByItem_IdAndSolicitante_Id(Long itemId,Long solicitanteId);
  boolean existsByItem_Id(Long itemId);
  List<Solicitacao> findBySolicitanteIdOrderByCriadaEmDesc(Long solicitanteId);
  List<Solicitacao> findByItem_Autor_IdOrderByCriadaEmDesc(Long autorId);
}
