package br.com.findit.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller public class InicioController {
  @GetMapping("/inicio") public String inicio(HttpSession sessao){return sessao.getAttribute("usuarioId")==null?"redirect:/login":"redirect:/itens";}
}
