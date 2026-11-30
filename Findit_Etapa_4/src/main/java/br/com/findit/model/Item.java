package br.com.findit.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="itens")
public class Item {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false,length=120) private String titulo;
  @Column(nullable=false,length=1200) private String descricao;
  @Column(name="local_ocorrencia",nullable=false,length=180) private String local;
  @Column(nullable=false) private LocalDate dataOcorrencia;
  @Column(nullable=false,length=20) private String tipo;
  @Column(nullable=false,length=50) private String categoria;
  @Column(length=500) private String fotoUrl;
  @Column(nullable=false,length=20) private String status="DISPONIVEL";
  @Column(nullable=false) private LocalDateTime criadoEm=LocalDateTime.now();
  @ManyToOne(optional=false) @JoinColumn(name="usuario_id") private Usuario autor;
  public Long getId(){return id;} public String getTitulo(){return titulo;} public void setTitulo(String v){titulo=v;}
  public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
  public String getLocal(){return local;} public void setLocal(String v){local=v;}
  public LocalDate getDataOcorrencia(){return dataOcorrencia;} public void setDataOcorrencia(LocalDate v){dataOcorrencia=v;}
  public String getTipo(){return tipo;} public void setTipo(String v){tipo=v;}
  public String getCategoria(){return categoria;} public void setCategoria(String v){categoria=v;}
  public String getFotoUrl(){return fotoUrl;} public void setFotoUrl(String v){fotoUrl=v;}
  public String getStatus(){return status;} public void setStatus(String v){status=v;}
  public LocalDateTime getCriadoEm(){return criadoEm;} public void setCriadoEm(LocalDateTime v){criadoEm=v;}
  public Usuario getAutor(){return autor;} public void setAutor(Usuario v){autor=v;}
}
