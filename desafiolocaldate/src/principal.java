import java.time.LocalDate;

public class principal {
    public static void main(String[] args) {
        usuario u = new  usuario(LocalDate.of(2005,04,20));
        if(u.determinarMaiorIdade()){
            System.out.println("usuario maior de idade");
            
        }else{
            System.out.println("usuario menor de idade");
        }
    }
}
