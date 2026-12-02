import java.util.ArrayList;
import java.util.List;

public class Revendedora {
    private List<Carro> carros;

    public Revendedora() {
        carros = new ArrayList<Carro>();
    }

    public void adicionarCarro(Carro c) {
        carros.add(c);
    }

    public Carro obterCarroPlaca(String placa) {

        for (Carro c : carros) {
            if (c.getPlaca().equalsIgnoreCase(placa)) {
                return c;
            }

        }
        return null;

    }

    public Carro obterCarroMaisCaro(int ano) {
        Carro maisCaro = null;
        for (Carro c : carros) {
            if (c.getAno() == ano) {
                if (maisCaro == null || c.getPreco() > maisCaro.getPreco()) {
                    maisCaro = c;
                }
            }
        }
        return maisCaro;

    }
    public List<Carro>obterCarroPorMarcaPreco(String marca,double x, double y){
        List<Carro> resultado = new ArrayList<>();
        for(Carro c : carros){
            if (c.getMarca().equalsIgnoreCase(marca) &&c.getPreco()>=x&&c.getPreco()<=y){
                resultado.add(c);
            }
        }
        return resultado;
    }
}






















