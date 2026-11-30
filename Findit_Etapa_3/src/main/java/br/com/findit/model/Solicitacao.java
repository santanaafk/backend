package br.com.findit.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="solicitacoes")
public class Solicitacao {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @ManyToOne(optional=false) @JoinColumn(name="item_id") private Item item;
  @ManyToOne(optional=false) @JoinColumn(name="solicitante_id") private Usuario solicitante;
  @Column(nullable=false,length=20) private String status="PENDENTE";
  @Column(nullable=false) private LocalDateTime criadaEm=LocalDateTime.now();
  public Long getId(){return id;} public Item getItem(){return item;} public void setItem(Item v){item=v;}
  public Usuario getSolicitante(){return solicitante;} public void setSolicitante(Usuario v){solicitante=v;}
  public String getStatus(){return status;} public void setStatus(String v){status=v;}
  public LocalDateTime getCriadaEm(){return criadaEm;}
}
