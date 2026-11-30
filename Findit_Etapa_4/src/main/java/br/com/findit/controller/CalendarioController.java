package br.com.findit.controller;
import br.com.findit.repository.ItemRepository;
import br.com.findit.util.SessaoUtil;
import jakarta.servlet.http.HttpSession;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller public class CalendarioController {
  private final ItemRepository itens;
  public CalendarioController(ItemRepository itens){this.itens=itens;}
  @GetMapping("/calendario") public String calendario(@RequestParam(required=false) Integer ano,@RequestParam(required=false) Integer mes,HttpSession sessao,Model model){
    if(SessaoUtil.usuarioId(sessao)==null)return "redirect:/login";
    YearMonth atual=ano==null||mes==null?YearMonth.now():YearMonth.of(ano,mes);
    List<Integer> dias=new ArrayList<>();int inicio=atual.atDay(1).getDayOfWeek().getValue()-1;
    for(int i=0;i<inicio;i++)dias.add(0);for(int d=1;d<=atual.lengthOfMonth();d++)dias.add(d);while(dias.size()%7!=0)dias.add(0);
    model.addAttribute("dias",dias);model.addAttribute("mes",atual.getMonth().getDisplayName(java.time.format.TextStyle.FULL,new java.util.Locale("pt","BR")));
    model.addAttribute("ano",atual.getYear());model.addAttribute("mesNumero",atual.getMonthValue());model.addAttribute("mesAnterior",atual.minusMonths(1));model.addAttribute("mesProximo",atual.plusMonths(1));model.addAttribute("hoje",java.time.LocalDate.now().getDayOfMonth());
    model.addAttribute("itens",itens.findByTipoAndDataOcorrenciaBetweenOrderByDataOcorrenciaDesc("PERDIDO",atual.atDay(1),atual.atEndOfMonth()));
    model.addAttribute("encontrados",itens.findByTipoAndDataOcorrenciaBetweenOrderByDataOcorrenciaDesc("ENCONTRADO",atual.atDay(1),atual.atEndOfMonth()));return "calendario";
  }
}
