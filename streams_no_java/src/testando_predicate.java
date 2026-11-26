import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;


public class testando_predicate {

    public class produto{
    String nome;
    Integer preco;
    }
    static void main() {
        //Mostra palvras de até um certotamanho
       //O predicate armazena em uma variavel do tipo Predicate
        //posteriormente no codigo podemos reutilizar esteprediado dentro de um if por exemplo
        List<String> namelist = new ArrayList<>();
        namelist.add("a");
        namelist.add("b");
        namelist.add("c");
        namelist.add("ass");
        namelist.add("bobie");
        namelist.add("cu");
        //declara a condição se a palavra for <n retorna true
        Predicate<String> tamanhoDaPalavra = (s ->s.length()<=5);
        for (String s : namelist){
            //reutilização do predicate.
            if (tamanhoDaPalavra.test(s)){
                System.out.println(s);
            }
        }

    }
}
