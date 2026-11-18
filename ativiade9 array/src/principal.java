import java.time.LocalDate;

public class principal {
    public static void main(String[] args) {

        pessoa p1 = new pessoa("wendell", LocalDate.of(2005,4,20));
        pessoa p2 = new pessoa("otavio", LocalDate.of(2000,4,20));



        familia f1 = new familia();

        f1.adicionarpessoa(p1);
        f1.adicionarpessoa(p2);


        System.out.println(f1.obterListaPessoa("wendell"));
        System.out.println(f1.encontrarPessoaMaisVelha()+" e a pessoa mais velha");











    }
}
