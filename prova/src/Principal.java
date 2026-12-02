import java.time.LocalDate;
import java.util.List;

public class Principal {
    public static void main(String[] args) {

        Carro c1= new Carro("Volkswagen",  "Gol","FTX2A45",2010,21.000,LocalDate.of(2025,3,14));
        Carro c2= new Carro("Chevrolet",  "Onix","JKM9B12",2015,38.000,LocalDate.of(2025,11,29));
        Carro c3= new Carro("Honda",  "Civic","LPR4C67",2010,34.000,LocalDate.of(2024,6,7));
        Carro c4= new Carro("Chevrolet","Cruze","QWE7D89",2019,79.000,LocalDate.of(2026,1,18));
        Carro c5= new Carro("Volkswagen","Polo","ZTR1F23",2019,58.000,LocalDate.of(2025,8,25));
Revendedora r1 = new Revendedora();

        r1.adicionarCarro(c1);
        r1.adicionarCarro(c2);
        r1.adicionarCarro(c3);
        r1.adicionarCarro(c4);
        r1.adicionarCarro(c5);

        System.out.println(r1.obterCarroPlaca("qwe7d8"));
        System.out.println(r1.obterCarroMaisCaro(2019));
        System.out.println(r1.obterCarroPorMarcaPreco("Volkswagen",70.000,79.000));
        System.out.println("preco "+c1.calcularDepreciacao(2030));
    }




    }









