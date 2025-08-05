public class AvaliacaoAdapter extends AvaliacaoNota {

    private IAvaliacao avaliacaoEstrela;

    public AvaliacaoAdapter(IAvaliacao avaliacaoEstrela) {
        this.avaliacaoEstrela = avaliacaoEstrela;
    }

    public String recuperarAvaliacao() {
        if (this.getNota() >= 9.0f)
            avaliacaoEstrela.setAvaliacao("*****");
        else
        if (this.getNota() >= 8.0f)
            avaliacaoEstrela.setAvaliacao("****");
        else
        if (this.getNota() >= 6.0f)
            avaliacaoEstrela.setAvaliacao("***");
        else
        if (this.getNota() >= 4.0f)
            avaliacaoEstrela.setAvaliacao("**");
        else
            avaliacaoEstrela.setAvaliacao("*");
        return avaliacaoEstrela.getAvaliacao();
    }

    public void salvarAvaliacao() {
        if (avaliacaoEstrela.getAvaliacao().equals("*****"))
            this.setNota(9.0f);
        else
        if (avaliacaoEstrela.getAvaliacao().equals("****"))
            this.setNota(8.0f);
        else
        if (avaliacaoEstrela.getAvaliacao().equals("***"))
            this.setNota(6.0f);
        else
        if (avaliacaoEstrela.getAvaliacao().equals("**"))
            this.setNota(4.0f);
        else
            this.setNota(0.0f);
    }
}