package com.screenMatch.modelos;

public class Serie extends Titulo{

    private int temporadas;
    private boolean ativa;
    private int epTemp;
    private int mPorEp;

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public int getEpTemp() {
        return epTemp;
    }

    public void setEpTemp(int epTemp) {
        this.epTemp = epTemp;
    }

    public int getmPorEp() {
        return mPorEp;
    }

    public void setmPorEp(int mPorEp) {
        this.mPorEp = mPorEp;
    }

    @Override

    public int getmDuracao(){
        return temporadas* epTemp*mPorEp;
    }
}
