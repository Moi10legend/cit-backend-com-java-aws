import Dominio.Mentoria;
import java.time.LocalDate;

public class Main{
    public static void main(String[] args) {
        Mentoria mentoriaJava = new Mentoria("Mentoria java", 
                                            "uma mentoria para java", 
                                            LocalDate.of(2027, 1, 25));

        System.out.println(mentoriaJava);

    }
}