package br.com.findit.model;
import jakarta.persistence.*;
@Entity @Table(name="usuarios")
public class Usuario {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false) private String nome;
  @Column(nullable=false,unique=true) private String email;
  @Column(nullable=false) private String senha;
  public Long getId(){return id;} public String getNome(){return nome;} public void setNome(String v){nome=v;}
  public String getEmail(){return email;} public void setEmail(String v){email=v;}
  public String getSenha(){return senha;} public void setSenha(String v){senha=v;}
}
