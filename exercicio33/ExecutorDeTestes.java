package exercicio33;

import java.lang.reflect.Method;

/*
    Ela deve ter um método public static void executarTestes(Object obj).
    Dentro deste método, use reflection para obter todos os métodos da classe do objeto recebido.
    Itere sobre os métodos e verifique, para cada um, se ele possui a anotação @Teste usando method.isAnnotationPresent(Teste.class).
    Se um método tiver a anotação, invoque-o dinamicamente usando method.invoke(obj).
 */

public class ExecutorDeTestes {
    public static void executarTestes(Object obj) {
        Class<?> classe = obj.getClass();
        for (Method metodo : classe.getDeclaredMethods()) {
            if (metodo.isAnnotationPresent(ITeste.class)) {
                try {
                    metodo.setAccessible(true); // Permite acessar métodos privados
                    metodo.invoke(obj); // Invoca o método no objeto fornecido
                } catch (Exception e) {
                    System.err.println("Erro ao executar o teste: " + metodo.getName());
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        Teste teste = new Teste();
        ExecutorDeTestes.executarTestes(teste);
    }
}
