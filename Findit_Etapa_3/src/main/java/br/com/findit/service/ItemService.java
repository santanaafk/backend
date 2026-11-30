package br.com.findit.service;
import br.com.findit.model.Item;
import br.com.findit.repository.ItemRepository;
import java.util.List;
import org.springframework.stereotype.Service;
@Service public class ItemService {
  private final ItemRepository itens;
  public ItemService(ItemRepository itens){this.itens=itens;}
  public List<Item> listar(){return itens.findAllByOrderByCriadoEmDesc();}
  public List<Item> buscar(String termo){return itens.findByTituloContainingIgnoreCaseOrDescricaoContainingIgnoreCaseOrderByCriadoEmDesc(termo,termo);}
  public Item salvar(Item item){return itens.save(item);}
}
