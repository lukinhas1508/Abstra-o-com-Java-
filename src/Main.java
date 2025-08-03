import br.com.dio.desafio.dominio.*;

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

        Conteudo conteudo = new Curso();
        Conteudo conteudo1= new Mentoria();

        Mentoria m = new Mentoria();

        m.setTitulo("Titulo Mentoria");
        m.setData(LocalDate.now());
        m.setDescricao("Descrição Mentoria");

       /* System.out.println(c);
        System.out.println(c2);

        System.out.println(m);
        */

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Tonnie Java Europe");
        bootcamp.setDescricao("Descrição do Bootcamp");
        bootcamp.getConteudos().add(c);
        bootcamp.getConteudos().add(c2);
        bootcamp.getConteudos().add(m);

        System.out.println("================================");

        Dev devLucas = new Dev();

        devLucas.setNome("Lucas");
        System.out.println("Conteudos inscritos Lucas:" + devLucas.getConteudosInscritos());
        System.out.println("Conteudos concluidos Lucas:" + devLucas.getConteudosConcluidos());

        System.out.println("================================");

        Dev devMau = new Dev();

        devMau.setNome("Mauricio");
        System.out.println("Conteudos inscritos Mauricio:" + devMau.getConteudosInscritos());
        System.out.println("Conteudos concluidos Mauricio:" + devMau.getConteudosConcluidos());

        System.out.println("================================");

        Dev devMathias = new Dev();

        devMau.setNome("Mathias");
        System.out.println("Conteudos inscritos Mathias:" + devMathias.getConteudosInscritos());
        System.out.println("Conteudos concluidos mathias:" + devMathias.getConteudosConcluidos());

        System.out.println("================================");

        Dev devPH = new Dev();

        devMau.setNome("PH");
        System.out.println("Conteudos inscritos PH: " + devPH.getConteudosInscritos());
        System.out.println("Conteudos concluidos PH:" + devPH.getConteudosConcluidos());

        System.out.println("================================");

    }

}
