public class AvaliacaoEstrela implements IAvaliacao {

    private String estrela;

    @Override
    public String getAvaliacao() {
        return this.estrela;
    }

    @Override
    public void setAvaliacao(String estrela) {
        this.estrela = estrela;
    }
}