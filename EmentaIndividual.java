class EmendaIndividual extends Emenda {
    private String tipoTransf;

    public EmendaIndividual(int id, String autor, double valor, String data, String tipoTransf) {
        super(id, autor, valor, data); 
        this.tipoTransf = tipoTransf;
    }

   public String getTipoTransf() { return this.tipoTransf; }
}

