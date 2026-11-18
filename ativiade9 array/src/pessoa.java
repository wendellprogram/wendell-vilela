import java.time.LocalDate;

public class pessoa {
    private String nome;
    private LocalDate datanasc;

    public pessoa(String nome, LocalDate datanasc) {
      setNome(nome);
      setDatanasc(datanasc);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome==null || nome.isBlank()){
            throw new IllegalArgumentException("nome invalido");
        }
        this.nome = nome;
    }

    public LocalDate getDatanasc() {
        return datanasc;
    }

    public void setDatanasc(LocalDate datanasc) {
        if(datanasc==null || datanasc.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("data invalida");
        }
        this.datanasc = datanasc;
    }

    @Override
    public String toString() {
        return "pessoa{" +
                "nome='" + nome + '\'' +
                ", datanasc=" + datanasc +
                '}';
    }
}
