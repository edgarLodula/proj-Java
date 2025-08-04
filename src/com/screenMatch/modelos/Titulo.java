package com.screenMatch.modelos;

public class Titulo {
    private String nome;
    private int yLancamento;
    private boolean plano;
    private double somaAvaliacao;
    private int totalAvaliacoes;
    private int mDuracao;

    public int getTotalAvaliacoes(){
        return totalAvaliacoes;
    }

    public String getNome() {
        return nome;
    }

    public int getyLancamento() {
        return yLancamento;
    }

    public boolean isPlano() {
        return plano;
    }

    public double getSomaAvaliacao() {
        return somaAvaliacao;
    }

    public int getmDuracao() {
        return mDuracao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setyLancamento(int yLancamento) {
        this.yLancamento = yLancamento;
    }

    public void setPlano(boolean plano) {
        this.plano = plano;
    }

    public void setmDuracao(int mDuracao) {
        this.mDuracao = mDuracao;
    }

    public void exibeFichaTecnica() {
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Ano de lançamento: %d\n", yLancamento);
    }
    public void avalia(double nota){
        somaAvaliacao += nota;
        totalAvaliacoes++;
    }

    public double retornaMedia(){
        return somaAvaliacao/totalAvaliacoes;
    }

}
