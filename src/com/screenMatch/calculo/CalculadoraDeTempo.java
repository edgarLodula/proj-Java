package com.screenMatch.calculo;

import com.screenMatch.modelos.Titulo;
import com.screenMatch.modelos.Filme;
import com.screenMatch.modelos.Serie;

public class CalculadoraDeTempo {

    private int tempoTotal;


    public int getTempoTotal(){
        return tempoTotal;
    }

//    public void inclui(Filme f){
//        tempoTotal += f.getmDuracao();
//    }
//    public void inclui(Serie s){
//        tempoTotal += s.getmDuracao();
//    }

    public void inclui(Titulo titulo){
        System.out.printf("\nAdicionando duração em minutos de %s \n",titulo.getNome());
        this.tempoTotal += titulo.getmDuracao();
        System.out.printf("O tempo para assistir ( %s )  é:  %s minutos\n", titulo.getNome(),tempoTotal);
    }



}
