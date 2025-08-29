package br.edu.unifei.ecot12.industria;

import java.util.ArrayList;
import java.util.List;

public class Projeto {

    private int numero;
    private float orcamento;
    private List<Componente> componentes = new ArrayList<Componente>();
    private Funcionario gerente;

    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }
    public float getOrcamento() {
        return orcamento;
    }
    public void setOrcamento(float orcamento) {
        this.orcamento = orcamento;
    }
    public List<Componente> getComponentes() {
        return componentes;
    }
    public void setComponentes(List<Componente> componentes) {
        this.componentes = componentes;
    }
    public Funcionario getGerente() {
        return gerente;
    }
    public void setGerente(Funcionario gerente) {
        this.gerente = gerente;
    }

}
