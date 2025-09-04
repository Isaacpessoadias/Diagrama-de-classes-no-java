abstract class Emenda {
    private int id;           
    private String autor;     
    private double valor;    
    private String data;      
    private String fase;      
    private double valorFase; 

    
    public Emenda(int id, String autor, double valor, String data) {
        this.id = id;
        this.autor = autor;
        this.valor = valor;
        this.data = data;
    }

    
    public void addDocumento(String fase, double valor) {
        this.fase = fase;
        this.valorFase = valor;
    }

    
    public double calcularTotal(String fase) {
        if (this.fase != null && this.fase.equals(fase)) {
            return this.valorFase;
        }
        return 0.0;
    }

    public int getId() { return this.id; }
    public String getAutor() { return this.autor; }
    public double getValor() { return this.valor; }
    public String getData() { return this.data; }
}
