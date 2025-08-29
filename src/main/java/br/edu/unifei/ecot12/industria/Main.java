package br.edu.unifei.ecot12.industria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Departamento d = new Departamento();
        d.setNome("Instituto de Engenharia de Software e Tecnologia da Informação");
        d.setOrcamento(2.45f);
        d.setSigla("IESTI");
        d.setLocalizacao("Campus Itajuba");

        Funcionario f = new Funcionario();
        f.setNome("Enzo");
        f.setMatricula(123456);
        
        f.setAdmissao(LocalDate.of(2005, 11, 20));

        d.getFuncionarios().add(f);

        Projeto p = new Projeto();
        p.setNumero(666);
        d.getProjetos().add(p);
        
        p.setGerente(f);

        System.out.println(f.getAdmissao());

    }
}