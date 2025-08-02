import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Curso c = new Curso();

        c.setTitulo("O Incrivel Mundo de Java");
        c.setDescricao("Java");
        c.setCargaHoraria(8);


        Curso c2 = new Curso();

        c2.setTitulo("O Incrivel Mundo de JS");
        c2.setDescricao("JS");
        c2.setCargaHoraria(4);



        Mentoria m = new Mentoria();

        m.setTitulo("Titulo Mentoria");
        m.setData(LocalDate.now());
        m.setDescricao("Descrição Mentoria");

        System.out.println(c);
        System.out.println(c2);

        System.out.println(m);
    }
}
