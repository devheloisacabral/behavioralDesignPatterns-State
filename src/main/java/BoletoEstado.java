public abstract class BoletoEstado {

    public abstract String getEstado();

    public boolean pagarBoleto(Boleto boleto){
        return false;
    }

    public boolean reabrirBoleto(Boleto boleto){
        return false;
    }

    public boolean gerarBoleto(Boleto boleto){
        return false;
    }

}
