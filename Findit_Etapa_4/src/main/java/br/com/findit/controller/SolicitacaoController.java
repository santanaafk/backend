package br.com.findit.controller;
import br.com.findit.model.Item;
import br.com.findit.model.Solicitacao;
import br.com.findit.model.Usuario;
import br.com.findit.repository.ItemRepository;
import br.com.findit.repository.SolicitacaoRepository;
import br.com.findit.repository.UsuarioRepository;
import br.com.findit.util.SessaoUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Controller public class SolicitacaoController {
  private final ItemRepository itens; private final UsuarioRepository usuarios; private final SolicitacaoRepository solicitacoes;
  public SolicitacaoController(ItemRepository itens,UsuarioRepository usuarios,SolicitacaoRepository solicitacoes){this.itens=itens;this.usuarios=usuarios;this.solicitacoes=solicitacoes;}
  @PostMapping("/itens/{id}/solicitar") public String solicitar(@PathVariable Long id,HttpSession sessao){
    Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";
    Item item=itens.findById(id).orElseThrow();
    if(!item.getAutor().getId().equals(uid)&&"DISPONIVEL".equals(item.getStatus())&&!solicitacoes.existsByItem_IdAndSolicitante_Id(id,uid)){
      Usuario pessoa=usuarios.findById(uid).orElseThrow();Solicitacao s=new Solicitacao();s.setItem(item);s.setSolicitante(pessoa);solicitacoes.save(s);
    }
    return "redirect:/perfil?solicitacao";
  }
  @PostMapping("/solicitacoes/{id}/decisao") public String decidir(@PathVariable Long id,@RequestParam String decisao,HttpSession sessao){
    Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";
    Solicitacao s=solicitacoes.findById(id).orElseThrow();
    if(!s.getItem().getAutor().getId().equals(uid)||!"PENDENTE".equals(s.getStatus()))return "redirect:/perfil";
    if("APROVAR".equals(decisao)){s.setStatus("APROVADA");s.getItem().setStatus("DEVOLVIDO");itens.save(s.getItem());}
    else if("RECUSAR".equals(decisao)){s.setStatus("RECUSADA");}
    solicitacoes.save(s);return "redirect:/perfil";
  }
}
