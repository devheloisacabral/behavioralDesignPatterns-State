public class BoletoEstadoAberto extends BoletoEstado{

    private BoletoEstadoAberto() {};
    private static BoletoEstadoAberto instance = new BoletoEstadoAberto();
    public static BoletoEstadoAberto getInstance() {
        return instance;
    }

    public String getEstado(){
        return "Aberto";
    }

    public boolean pagarBoleto(Boleto boleto){
        boleto.setEstado(BoletoEstadoPago.getInstance());
        return true;
    }
}
