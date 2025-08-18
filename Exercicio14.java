/*
 * Unicidade de E-mails (HashSet): Crie um HashSet para armazenar endereços de e-mail (Strings). 
 * Tente adicionar alguns e-mails, incluindo um que seja duplicado. 
 * Imprima o tamanho do Set para confirmar que o e-mail duplicado não foi adicionado.
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Exercicio14 {
    public static void main(String[] args) {
        HashSet<String> emails = new HashSet<>();
        List<String> enderecos = Arrays.asList("email1@mail.com", "email2@mail.com", "email2@mail.com", "email3@mail.com");
        for (String endereco : enderecos) {
            emails.add(endereco);
        }
        System.out.println("Numero de emails: " + emails.size());
    }
}
