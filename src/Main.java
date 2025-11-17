import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Conteudo;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("curso java");
        curso1.setDescricao("descrição curso java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso js");
        curso2.setDescricao("descrição curso js");
        curso2.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria java");
        mentoria.setDescricao("descriçao mentoria java");
        mentoria.setData(LocalDate.now());

        /*System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria);*/

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devTayara = new Dev();
        devTayara.setNome("devTayara Java Developer");
        devTayara.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos Inscritos Tayara" + devTayara.getConteudosInscritos());
        devTayara.progredir();
        System.out.println("----");
        System.out.println("Conteudos Inscritos Tayara" + devTayara.getConteudosInscritos());
        System.out.println("Conteudos Concluidos Tayara" + devTayara.getConteudosConcluidos());
        System.out.println("XP:" + devTayara.calcularTotalXp());

        System.out.println("----------");

        Dev devRomero = new Dev();
        devRomero.setNome("devRomero Java Developer");
        devRomero.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos Inscritos Romero" + devRomero.getConteudosInscritos());
        devRomero.progredir();
        System.out.println("----");
        System.out.println("Conteudos Inscritos Romero" + devRomero.getConteudosInscritos());
        System.out.println("Conteudos Concluidos Romero" + devRomero.getConteudosConcluidos());
        System.out.println("XP:" + devRomero.calcularTotalXp());


    }
}
