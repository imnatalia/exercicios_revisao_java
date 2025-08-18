package exercicio32;

/*
 * Objetivo: Crie uma classe Configuracao com um atributo private String urlConexao = "localhost:5432";. 
 * Em outra classe, crie um método main que, sem usar getters ou setters, utilize reflection para alterar 
 * o valor deste atributo privado para "db.producao.com:5432". Ao final, imprima o valor para confirmar a 
 * alteração.
 */
import java.lang.reflect.Field;
public class Exercicio32 {
    public static void main(String[] args) {
        Configuracao configuracao = new Configuracao();
        try {
            Field campo = configuracao.getClass().getDeclaredField("urlConexao");
            campo.setAccessible(true);
            campo.set(configuracao, "db.producao.com:5432");
            System.out.println(campo.get(configuracao));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
