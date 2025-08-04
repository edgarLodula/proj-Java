package com.screenMatch.modelos;

import com.screenMatch.calculo.Classificavel;

public class Filme extends Titulo implements Classificavel {
    private String diretor;


    public String getDiretor(){
        return diretor;
    }

    private void setDiretor(String diretor){
        this.diretor=diretor;
    }

    @Override
    public int getclassificacao() {
        return (int)retornaMedia()/2;
    }
}
