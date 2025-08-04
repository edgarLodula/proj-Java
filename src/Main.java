import com.screenMatch.calculo.CalculadoraDeTempo;
import com.screenMatch.calculo.FiltroRecomendacao;
import com.screenMatch.modelos.Episodio;
import com.screenMatch.modelos.Filme;
import com.screenMatch.modelos.Serie;


public class Main {
    public static void main(String[] arg) {
        Filme movie = new Filme();

        movie.setNome("Senhor dos anéis: A sociedade do anél");
        movie.setyLancamento(2002);
        movie.setmDuracao(208);


        movie.exibeFichaTecnica();
        movie.avalia(8);
        movie.avalia(10);
        movie.avalia(5);
        System.out.printf("Total de avaliações: %s\n",movie.getTotalAvaliacoes());
        System.out.printf("Média de avaliações: %s\n",movie.retornaMedia());



        Serie lost= new Serie();
        lost.setNome("Lost");
        lost.setyLancamento(2000);
        lost.exibeFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpTemp(10);
        lost.setmPorEp(50);
        System.out.printf("Duração para maratonar ( %s ) : %s min\n",lost.getNome(),lost.getmDuracao());

        Filme favorito = new Filme();
        favorito.setNome("The Matrix");
        favorito.setyLancamento(1999);
        favorito.setmDuracao(135);
        favorito.setPlano(true);

        Filme outro = new Filme();
        outro.setNome("John Wick");
        outro.setyLancamento(2014);
        outro.setmDuracao(101);
        outro.setPlano(true);

        Serie serie = new Serie();
        serie.setNome("La Casa de Papel");
        serie.setyLancamento(2017);
        serie.setPlano(true);
        serie.setAtiva(true);
        serie.setTemporadas(5);
        serie.setEpTemp(10);
        serie.setmPorEp(45);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(favorito);
        calculadora.inclui(outro);
        calculadora.inclui(serie);

        FiltroRecomendacao filtro = new FiltroRecomendacao();

        Episodio episodio =new Episodio();
        episodio.setSerie(lost);
        episodio.setNumero(1);
        filtro.filtra(episodio);




    }
}
