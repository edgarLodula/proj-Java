package com.screenMatch.calculo;


public class FiltroRecomendacao{
    private String recomendacao;

    public void filtra(Classificavel classificavel) {
        if(classificavel.getclassificacao() >=4){
            System.out.println("\nEste título está entre os preferidos do momento");
        }else if(classificavel.getclassificacao() >=2) {
            System.out.println("\nEsse título está sendo muito bem avaliado no momento");
        }else {
            System.out.println("\nColoque esse título na sua lista para assistir depois");
        }
    }
}
