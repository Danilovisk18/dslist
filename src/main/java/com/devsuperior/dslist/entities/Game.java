package com.devsuperior.dslist.entities;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "tb_game")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private Integer ano;
    private String genero;
    private String plataforma;
    private double score;
    private String imagUrl;
    private String breveDescricao;
    private String longaDescricao;

    public Game(){
    }

    public Game(Long id, String titulo, Integer ano, String genero, String plataforma, double score, String imagUrl,
    String breveDescricao,String longaDescricao){
        this.id = id;
        this.titulo = titulo;
        this.ano = ano;
        this.genero = genero;
        this.plataforma = plataforma;
        this.score = score;
        this.imagUrl = imagUrl;
        this.breveDescricao = breveDescricao;
        this.longaDescricao = longaDescricao;
    }

    //getters
    public Long getId(){
        return this.id;
    }
    public String getTitulo(){
        return this.titulo;
    }
    public Integer getAno(){
        return this.ano;
    }
    public String getGenero(){
        return this.genero;
    }
    public String getPlataforma(){
        return this.plataforma;
    }
    public double getScore(){
        return this.score;
    }
    public String getImagUr(){
        return this.imagUrl;
    }
    public String getBreveDescricao(){
        return this.breveDescricao;
    }
    public String getLongaDescricao(){
        return this.longaDescricao;
    }
    //setters
    public void setId(Long id){
        this.id = id;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public void setAno(Integer ano){
        this.ano = ano;
    }
    public void setGenero(String genero){
        this.genero = genero;
    }
    public void setPlataforma(String plataforma){
        this.plataforma = plataforma;
    }
    public void setScore(double score){
        this.score = score;
    }
    public void setImagUr(String imagUr){
        this.imagUrl = imagUr;
    }
    public void setBreveDescricao(String breveDescricao){
        this.breveDescricao = breveDescricao;
    }
    public void setLongaDescricao(String longaDescricao){
        this.longaDescricao = longaDescricao;
    }

    @Override
    public int hashCode(){
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj)
            return true;
        
        if(obj == null)
            return false;
        
        if(getClass() != obj.getClass())
            return false;
        Game other = (Game) obj;
        return Objects.equals(id, other.id);
        }
    


}
