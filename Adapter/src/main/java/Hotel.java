public class Hotel {

    IAvaliacao avaliacao;
    AvaliacaoAdapter persistencia;

    public Hotel() {
        avaliacao = new AvaliacaoEstrela();
        persistencia = new AvaliacaoAdapter(avaliacao);
    }

    public void setAvaliacao(String estrela) {
        avaliacao.setAvaliacao(estrela);
        persistencia.salvarAvaliacao();
    }

    public String getAvaliacao() {
        return persistencia.recuperarAvaliacao();
    }

    // Método apenas para mostrar que está convertendo estrela para nota através do adaptador
    public float getNota() {
        return persistencia.getNota();
    }

}