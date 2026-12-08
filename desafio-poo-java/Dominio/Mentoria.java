package Dominio;

import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

public class Mentoria extends Conteudo{
    private LocalDate data;

    public Mentoria(String titulo, String descricao, LocalDate data){
        super(titulo, descricao);
        this.data = data;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override 
    public String toString(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return "Mentoria: " + "\n" +
                "titulo: " + getTitulo() + "\n" +
                "descricao: " + getDescricao() + "\n" +
                "data: " + this.data.format(formatter) + "\n"
        ;
    }

    @Override
    public double calcularXP(){
        return XpPadrao + 20;
    }
}
