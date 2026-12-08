package Dominio;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class Dev {
    private String nome;
    private List<Conteudo> conteudosInscritos = new LinkedList<>();
    private List<Conteudo> conteudosConcluidos = new LinkedList<>();

    public void inscreverBootcamp(Bootcamp bootcamp){
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }

    public void progredir(){
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if(conteudo.isPresent()){
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
        }else{
            System.out.println("Você não está inscrito no bootcamp.");
        }
    }

    public double calcularTotalXp(){
        return conteudosConcluidos.stream().mapToDouble(conteudo -> conteudo.calcularXP()).sum();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public void setConteudosInscritos(List<Conteudo> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    public List<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    public void setConteudosConcluidos(List<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }
    // public List<Conteudo> getConteudosInscritos(){
    //     return this.conteudosInscritos;
    // }

    // public void addConteudoInscrito(Conteudo conteudo){
    //     this.conteudosInscritos.add(conteudo);
    // }

    // public List<Conteudo> getConteudosConcluidos(){
    //     return this.conteudosConcluidos;
    // }

    // public void addConteudoConcluido(Conteudo conteudo){
    //     this.conteudosConcluidos.add(conteudo);
    // }
}
