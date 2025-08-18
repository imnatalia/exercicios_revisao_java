package exercicio31;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class AnalisadorDeClasse {
    public static void inspecionar(Object obj) {
        Class<?> classe = obj.getClass();
        System.out.println("Classe: " + classe.getName());
        
        // Exibindo os atributos da classe
        System.out.println("Atributos:");
        for (Field campo : classe.getDeclaredFields()) {
            campo.setAccessible(true);
            System.out.println("- " + campo.getName());
        }
        // Exibindo os métodos da classe
        System.out.println("Métodos:");
        for (Method metodo : classe.getDeclaredMethods()) {
            metodo.setAccessible(true);
            System.out.println("- " + metodo.getName());
        }

    }
}
