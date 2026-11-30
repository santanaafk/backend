package br.com.findit.controller;
import br.com.findit.model.Usuario;
import br.com.findit.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class AuthController {
  private final UsuarioRepository usuarios; private final PasswordEncoder encoder;
  public AuthController(UsuarioRepository usuarios,PasswordEncoder encoder){this.usuarios=usuarios;this.encoder=encoder;}
  @GetMapping("/") public String raiz(HttpSession sessao){return sessao.getAttribute("usuarioId")==null?"redirect:/login":"redirect:/inicio";}
  @GetMapping("/cadastro") public String telaCadastro(){return "cadastro";}
  @PostMapping("/cadastro") public String cadastrar(@RequestParam String nome,@RequestParam String email,@RequestParam String senha,Model model){
    nome=nome.trim(); email=email.trim().toLowerCase();
    if(nome.isBlank()||email.isBlank()||senha.length()<6){model.addAttribute("erro","Preencha todos os campos. A senha deve ter pelo menos 6 caracteres.");return "cadastro";}
    if(usuarios.existsByEmail(email)){model.addAttribute("erro","Este e-mail já está cadastrado.");return "cadastro";}
    Usuario u=new Usuario();u.setNome(nome);u.setEmail(email);u.setSenha(encoder.encode(senha));usuarios.save(u);
    return "redirect:/login?cadastro";
  }
  @GetMapping("/login") public String telaLogin(){return "login";}
  @PostMapping("/login") public String entrar(@RequestParam String email,@RequestParam String senha,HttpSession sessao,Model model){
    Usuario u=usuarios.findByEmail(email.trim().toLowerCase()).orElse(null);
    if(u==null||!encoder.matches(senha,u.getSenha())){model.addAttribute("erro","E-mail ou senha incorretos.");return "login";}
    sessao.setAttribute("usuarioId",u.getId());return "redirect:/inicio";
  }
  @PostMapping("/sair") public String sair(HttpSession sessao){sessao.invalidate();return "redirect:/login";}
}
