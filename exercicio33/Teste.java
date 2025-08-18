package exercicio33;

public class Teste {
    @ITeste
    public void testeSoma() {
        System.out.println("Executando testeSoma: SUCESSO");
    }

    public void metodoComum() {
        System.out.println("Este não é um teste.");
    }

    @ITeste
    public void testeLogin() {
        System.out.println("Executando testeLogin: SUCESSO");
    }
}

