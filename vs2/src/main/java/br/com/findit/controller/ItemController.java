package br.com.findit.controller;
import br.com.findit.model.Item;
import br.com.findit.model.Usuario;
import br.com.findit.repository.ItemRepository;
import br.com.findit.repository.UsuarioRepository;
import br.com.findit.service.ItemService;
import br.com.findit.util.SessaoUtil;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class ItemController {
  private final ItemService service; private final ItemRepository itens; private final UsuarioRepository usuarios;
  public ItemController(ItemService service,ItemRepository itens,UsuarioRepository usuarios){this.service=service;this.itens=itens;this.usuarios=usuarios;}
  @GetMapping("/itens") public String listar(@RequestParam(required=false) String q,HttpSession sessao,Model model){
    if(SessaoUtil.usuarioId(sessao)==null)return "redirect:/login";
    model.addAttribute("itens",q==null||q.isBlank()?service.listar():service.buscar(q.trim()));model.addAttribute("q",q);return "itens";
  }
  @GetMapping("/itens/novo") public String novo(HttpSession sessao){return SessaoUtil.usuarioId(sessao)==null?"redirect:/login":"item-form";}
  @PostMapping("/itens") public String criar(@RequestParam String titulo,@RequestParam String descricao,@RequestParam String local,@RequestParam LocalDate dataOcorrencia,@RequestParam String tipo,@RequestParam String categoria,@RequestParam(required=false) String fotoUrl,HttpSession sessao,Model model){
    Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";
    if(titulo.isBlank()||descricao.isBlank()||local.isBlank()||!tipoValido(tipo)){model.addAttribute("erro","Confira os campos e selecione se o objeto foi perdido ou encontrado.");return "item-form";}
    Usuario autor=usuarios.findById(uid).orElseThrow();Item item=new Item();item.setTitulo(titulo.trim());item.setDescricao(descricao.trim());item.setLocal(local.trim());item.setDataOcorrencia(dataOcorrencia);item.setTipo(tipo);item.setCategoria(categoria);item.setFotoUrl(fotoUrl);item.setAutor(autor);service.salvar(item);return "redirect:/itens";
  }
  @GetMapping("/itens/{id}") public String detalhe(@PathVariable Long id,HttpSession sessao,Model model){if(SessaoUtil.usuarioId(sessao)==null)return "redirect:/login";Item item=itens.findById(id).orElseThrow();model.addAttribute("item",item);return "item-detalhe";}
  private boolean tipoValido(String tipo){return "PERDIDO".equals(tipo)||"ENCONTRADO".equals(tipo);}
}
