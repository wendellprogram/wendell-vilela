import java.time.LocalDate;
import java.time.Period;

public class usuario {
private LocalDate datanasc;

    public usuario(LocalDate datanasc) {
        setDatanasc(datanasc);
    }
   /// public boolean determinarMaiorIdade(){
      //  int idade = Period.between(datanasc,LocalDate.now()).getYears();
      //  if(idade>=18){
       //     return true;
       // }else{
       //     return false;
      // }
   // }
   public boolean determinarMaiorIdade() {
       return Period.between(datanasc, LocalDate.now()).getYears() >= 18;
   }
   //metodo simplificado


    public LocalDate getDatanasc() {
        return datanasc;
    }

    public void setDatanasc(LocalDate datanasc) {
        if(datanasc==null || datanasc.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("data invalida");
        }
        this.datanasc = datanasc;
    }

    @Override
    public String toString() {
        return "usuario{" +
                "datanasc=" + datanasc +
                '}';
    }

}
