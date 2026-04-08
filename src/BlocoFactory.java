import java.util.HashMap;
import java.util.Map;

public class BlocoFactory {

    private static final Map<String,TipoBloco> blocos = new HashMap<>();

    public static TipoBloco getBloco(String nome, String textura, boolean solido){

        String key = nome + "-" + textura + "-" + solido;

        if (!blocos.containsKey(key)) {
            blocos.put(key,new TipoBloco(nome, textura, solido));
        }
        return blocos.get(key);
    }

}
