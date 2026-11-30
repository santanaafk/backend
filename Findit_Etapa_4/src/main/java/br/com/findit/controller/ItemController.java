package br.com.findit.controller;
import br.com.findit.model.Item;
import br.com.findit.model.Usuario;
import br.com.findit.repository.ItemRepository;
import br.com.findit.repository.UsuarioRepository;
import br.com.findit.repository.SolicitacaoRepository;
import br.com.findit.service.ItemService;
import br.com.findit.util.SessaoUtil;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class ItemController {
  private final ItemService service;private final ItemRepository itens;private final UsuarioRepository usuarios;private final SolicitacaoRepository solicitacoes;
  public ItemController(ItemService service,ItemRepository itens,UsuarioRepository usuarios,SolicitacaoRepository solicitacoes){this.service=service;this.itens=itens;this.usuarios=usuarios;this.solicitacoes=solicitacoes;}
  @GetMapping("/itens") public String listar(@RequestParam(required=false) String q,@RequestParam(required=false) String tipo,@RequestParam(required=false) LocalDate data,HttpSession sessao,Model model){
    if(SessaoUtil.usuarioId(sessao)==null)return "redirect:/login";
    var lista=service.listar();
    if(q!=null&&!q.isBlank())lista=lista.stream().filter(i->i.getTitulo().toLowerCase().contains(q.toLowerCase())||i.getDescricao().toLowerCase().contains(q.toLowerCase())).toList();
    if(tipo!=null&&!tipo.isBlank())lista=lista.stream().filter(i->i.getTipo().equals(tipo)).toList();
    if(data!=null)lista=lista.stream().filter(i->i.getDataOcorrencia().equals(data)).toList();
    model.addAttribute("itens",lista);model.addAttribute("q",q);model.addAttribute("tipo",tipo);model.addAttribute("data",data);return "itens";
  }
  @GetMapping("/itens/novo") public String novo(HttpSession sessao){return SessaoUtil.usuarioId(sessao)==null?"redirect:/login":"item-form";}
  @PostMapping("/itens") public String criar(@RequestParam String titulo,@RequestParam String descricao,@RequestParam String local,@RequestParam LocalDate dataOcorrencia,@RequestParam String tipo,@RequestParam String categoria,@RequestParam(required=false) String fotoUrl,HttpSession sessao,Model model){
    Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";
    if(!valido(titulo,descricao,local,tipo,dataOcorrencia)){model.addAttribute("erro","Confira os campos. Título, descrição, local, data e tipo são obrigatórios.");return "item-form";}
    Item item=new Item();preencher(item,titulo,descricao,local,dataOcorrencia,tipo,categoria,fotoUrl);item.setAutor(usuarios.findById(uid).orElseThrow());service.salvar(item);return "redirect:/itens";
  }
  @GetMapping("/itens/{id}") public String detalhe(@PathVariable Long id,HttpSession sessao,Model model){if(SessaoUtil.usuarioId(sessao)==null)return "redirect:/login";model.addAttribute("item",itens.findById(id).orElseThrow());model.addAttribute("usuarioId",SessaoUtil.usuarioId(sessao));return "item-detalhe";}
  @GetMapping("/itens/{id}/editar") public String editar(@PathVariable Long id,HttpSession sessao,Model model){Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";Item item=itens.findById(id).orElseThrow();if(!item.getAutor().getId().equals(uid))return "redirect:/itens";model.addAttribute("item",item);return "item-editar";}
  @PostMapping("/itens/{id}/editar") public String atualizar(@PathVariable Long id,@RequestParam String titulo,@RequestParam String descricao,@RequestParam String local,@RequestParam LocalDate dataOcorrencia,@RequestParam String tipo,@RequestParam String categoria,@RequestParam(required=false) String fotoUrl,HttpSession sessao,Model model){Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";Item item=itens.findById(id).orElseThrow();if(!item.getAutor().getId().equals(uid))return "redirect:/itens";if(!valido(titulo,descricao,local,tipo,dataOcorrencia)){model.addAttribute("item",item);model.addAttribute("erro","Confira os campos obrigatórios.");return "item-editar";}preencher(item,titulo,descricao,local,dataOcorrencia,tipo,categoria,fotoUrl);itens.save(item);return "redirect:/itens/{id}";}
  @PostMapping("/itens/{id}/excluir") public String excluir(@PathVariable Long id,HttpSession sessao){Long uid=SessaoUtil.usuarioId(sessao);if(uid==null)return "redirect:/login";Item item=itens.findById(id).orElseThrow();if(item.getAutor().getId().equals(uid)&&item.getStatus().equals("DISPONIVEL")&&!solicitacoes.existsByItem_Id(id))itens.delete(item);return "redirect:/perfil";}
  private boolean valido(String t,String d,String l,String tipo,LocalDate data){return t!=null&&!t.isBlank()&&d!=null&&!d.isBlank()&&l!=null&&!l.isBlank()&&data!=null&&tipoValido(tipo);}
  private boolean tipoValido(String t){return "PERDIDO".equals(t)||"ENCONTRADO".equals(t);}
  private void preencher(Item i,String t,String d,String l,LocalDate data,String tipo,String categoria,String foto){i.setTitulo(t.trim());i.setDescricao(d.trim());i.setLocal(l.trim());i.setDataOcorrencia(data);i.setTipo(tipo);i.setCategoria(categoria);i.setFotoUrl(foto==null||foto.isBlank()?null:foto.trim());}
}
