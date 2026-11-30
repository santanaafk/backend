package br.com.findit.controller;
import br.com.findit.repository.ItemRepository;
import br.com.findit.repository.SolicitacaoRepository;
import br.com.findit.repository.UsuarioRepository;
import br.com.findit.util.SessaoUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller public class PerfilController {
  private final ItemRepository itens;private final SolicitacaoRepository solicitacoes;private final UsuarioRepository usuarios;
  public PerfilController(ItemRepository itens,SolicitacaoRepository solicitacoes,UsuarioRepository usuarios){this.itens=itens;this.solicitacoes=solicitacoes;this.usuarios=usuarios;}
  @GetMapping("/perfil") public String perfil(HttpSession sessao,Model model){Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";
    model.addAttribute("usuario",usuarios.findById(uid).orElseThrow());model.addAttribute("meusItens",itens.findByAutor_IdOrderByCriadoEmDesc(uid));
    model.addAttribute("minhasSolicitacoes",solicitacoes.findBySolicitanteIdOrderByCriadaEmDesc(uid));model.addAttribute("solicitacoesRecebidas",solicitacoes.findByItem_Autor_IdOrderByCriadaEmDesc(uid));return "perfil";}
}
