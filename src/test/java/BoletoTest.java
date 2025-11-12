import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BoletoTest {

    Boleto boleto;

    @BeforeEach
    public void setup(){
        boleto = new Boleto();
    }

    @Test
    public void naoDeveAbrirBoletoAberto(){
        boleto.setEstado(BoletoEstadoAberto.getInstance());
        assert(!boleto.reabrirBoleto());
    }

    @Test
    public void devePagarBoletoAberto(){
        boleto.setEstado(BoletoEstadoAberto.getInstance());
        assert(boleto.pagarBoleto());
    }

    @Test
    public void deveReabrirBoletoVencido(){
        boleto.setEstado(BoletoEstadoVencido.getInstance());
        assert(boleto.reabrirBoleto());
    }

    @Test
    public void naoDevePagarBoletoPago(){
        boleto.setEstado(BoletoEstadoPago.getInstance());
        assert(!boleto.pagarBoleto());
    }

    @Test
    public void naoDeveReabrirBoletoAberto(){
        boleto.setEstado(BoletoEstadoAberto.getInstance());
        assert(!boleto.reabrirBoleto());
    }

    @Test
    public void naoDeveReabrirBoletoPago(){
        boleto.setEstado(BoletoEstadoPago.getInstance());
        assert(!boleto.reabrirBoleto());
    }
}
