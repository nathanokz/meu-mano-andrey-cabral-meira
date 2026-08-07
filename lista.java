//Revisao POO

//1.

public class Contador {
    private int valorContador;
    public void zerarContador() {
        this.valorContador = 0;
    }
    public void incrementarContador(){
        this.valorContador += 1;
    }
    public int mostrarContador(){
        return this.valorContador;
    }
}

//2.

import java.util.ArrayList;
import java.util.List;

public class Pais {
    private String codigo;
    private String nome;
    private int populacao;
    private double dimensao;
    private List<Pais> fronteiras = new ArrayList<>();
    public Pais(String codigo, String nome, double dimensao){
        this.codigo = codigo;
        this.nome = nome;
        this.dimensao = dimensao;
    }
    public String getCodigo() {
        return codigo;
    }
    public String getNome(){
        return nome;
    }
    public int getPopulacao(){
        return populacao;
    }
    public double getDimensao(){
        return dimensao;
    }
    public List<Pais> getFronteiras(){
        return fronteiras;
    }
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPopulacao(int populacao){
        this.populacao = populacao;
    }
    public void setDimensao(double dimensao){
        this.dimensao = dimensao;
    }
    public void setFronteiras(List<Pais> fronteiras) {
        this.fronteiras = fronteiras;
    }
    public String verificaPaisesIguais(Pais p1, Pais p2) {
        if (p1.getCodigo().toLowerCase().equals(p2.getCodigo().toLowerCase())) {
            return "paises iguais";
        } else {return "paises diferentes";}
    }
    public String paisVizinho(Pais p1, Pais p2){
        for (Pais p : p1.getFronteiras()) {
            if (p2.getFronteiras().contains(p)) {
                return "pais vizinho";
            }
        }
        return "pais nao vizinho";
    }
    public double densidadePopulacional(Pais p){
        return p.getPopulacao() / p.getDimensao();
    }
    public List<Pais> listaPaisesVizinhos(Pais p1, Pais p2) {
        List<Pais> paisesVizinhos = new ArrayList<>();
        for (Pais p : p1.getFronteiras()) { 
            if (p2.getFronteiras().contains(p)) {
                paisesVizinhos.add(p);
            }
        }
        return paisesVizinhos;
    }
}

//3.

import java.util.ArrayList;
import java.util.List;

public class Continente {
    private String nome;
    private List<Pais> paises = new ArrayList<>();
    public Continente(String nome){
        this.nome = nome;
    }
    public void adicionarPaises(List<Pais> paises){
        this.paises = paises;
    }
    public double dimensaoContinente(){
        double dimensao = 0;
        for (Pais p : paises) {
            dimensao += p.getDimensao();
        }
        return dimensao;
    }
    public int populacaoTotal(){
        int populacao = 0;
        for (Pais p : paises) {
            populacao += p.getPopulacao();
        }
        return populacao;
    }
    public double densidadePopulacional(){
        int populacao = 0;
        for (Pais p : paises) {
            populacao += p.getPopulacao();
        }
        return populacao / dimensaoContinente();
    }
    public int maiorPopulacao(){
        return 0;
    }
}
