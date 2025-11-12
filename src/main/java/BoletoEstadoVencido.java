public class BoletoEstadoVencido extends BoletoEstado{
    private BoletoEstadoVencido() {};
    private static BoletoEstadoVencido instance = new BoletoEstadoVencido();
    public static BoletoEstadoVencido getInstance() {
        return instance;
    }
    public String getEstado(){
        return "Vencido";
    }

    public boolean reabrirBoleto(Boleto boleto){
        boleto.setEstado(BoletoEstadoVencido.getInstance());
        return true;
    }
}
