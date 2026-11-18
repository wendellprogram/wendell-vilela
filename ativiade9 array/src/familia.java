import java.util.ArrayList;
import java.util.List;

public class familia {

    private List<pessoa> pessoas;
    public familia(){pessoas= new ArrayList<pessoa>();}
    public void adicionarpessoa(pessoa p ){pessoas.add(p);}

    public List<pessoa> obterListaPessoa(String nome){
        List<pessoa> pessoaPorFamilia = new ArrayList<>();
        for(pessoa p : pessoas){
            if(p.getNome().equals(nome)){
                pessoaPorFamilia.add(p);
            }
        }
        return pessoaPorFamilia;
    }
    public pessoa encontrarPessoaMaisVelha() {

        if (pessoas.isEmpty()) {
            return null;
        }

        pessoa maisVelha = pessoas.get(0);

        for (pessoa p : pessoas) {

            if (p.getDatanasc().isBefore(maisVelha.getDatanasc())) {
                maisVelha = p;
            }
        }

        return maisVelha;
    }

}