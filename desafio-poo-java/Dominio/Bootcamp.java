package Dominio;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

public class Bootcamp {
    private String nome;
    private String descricao;
    private final LocalDate dataInicio = LocalDate.now();
    private final LocalDate dataFinal = dataInicio.plusDays(45);
    private List<Dev> devsInscritos = new LinkedList<>();
    private List<Conteudo> conteudos = new LinkedList<>();
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public LocalDate getDataInicio() {
        return dataInicio;
    }
    public LocalDate getDataFinal() {
        return dataFinal;
    }
    public List<Dev> getDevsInscritos() {
        return devsInscritos;
    }
    public void setDevsInscritos(List<Dev> devsInscritos) {
        this.devsInscritos = devsInscritos;
    }
    public List<Conteudo> getConteudos() {
        return conteudos;
    }
    public void setConteudos(List<Conteudo> conteudos) {
        this.conteudos = conteudos;
    }

    
}
