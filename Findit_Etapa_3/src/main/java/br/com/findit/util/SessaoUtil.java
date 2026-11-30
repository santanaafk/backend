package br.com.findit.util;
import jakarta.servlet.http.HttpSession;
public final class SessaoUtil {
  private SessaoUtil(){}
  public static Long usuarioId(HttpSession sessao){return (Long)sessao.getAttribute("usuarioId");}
}
