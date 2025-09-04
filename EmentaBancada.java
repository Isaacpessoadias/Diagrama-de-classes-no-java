class EmendaBancada extends Emenda {
    private String bancada;

    public EmendaBancada(int id, String autor, double valor, String data, String bancada) {
        super(id, autor, valor, data);
        this.bancada = bancada;
    }

    public String getBancada() { return this.bancada; }
}