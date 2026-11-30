package br.com.findit.controller;
import br.com.findit.repository.UsuarioRepository;
import br.com.findit.util.SessaoUtil;
import jakarta.servlet.http.HttpSession;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller public class InicioController {
  private final UsuarioRepository usuarios;
  public InicioController(UsuarioRepository usuarios){this.usuarios=usuarios;}
  @GetMapping("/inicio") public String inicio(HttpSession sessao,Model model){
    Long id=SessaoUtil.usuarioId(sessao);if(id==null)return "redirect:/login";
    model.addAttribute("usuario",usuarios.findById(id).orElseThrow());
    YearMonth mes=YearMonth.now();List<Integer> dias=new ArrayList<>();
    int deslocamento=mes.atDay(1).getDayOfWeek().getValue()-1;
    for(int i=0;i<deslocamento;i++)dias.add(0);
    for(int d=1;d<=mes.lengthOfMonth();d++)dias.add(d);
    while(dias.size()%7!=0)dias.add(0);
    model.addAttribute("dias",dias);model.addAttribute("mes",mes.getMonth().getDisplayName(java.time.format.TextStyle.FULL,new java.util.Locale("pt","BR")));
    model.addAttribute("ano",mes.getYear());model.addAttribute("hoje",mes.atDay(java.time.LocalDate.now().getDayOfMonth()).getDayOfMonth());
    return "inicio";
  }
}
