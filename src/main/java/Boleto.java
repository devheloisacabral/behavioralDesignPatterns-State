public class Boleto {

    private String nome;
    private BoletoEstado estado;

    public Boleto(){
        this.estado = BoletoEstadoAberto.getInstance();
    }

    public void setEstado(BoletoEstado estado){
        this.estado = estado;
    }

    public boolean pagarBoleto(){
        return estado.pagarBoleto(this);
    }

    public boolean reabrirBoleto(){
        return estado.reabrirBoleto(this);
    }

    public boolean gerarBoleto(){
        return estado.gerarBoleto(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BoletoEstado getEstado() {
        return estado;
    }
}
