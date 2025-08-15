import java.util.Scanner;

public class Assistencia {
        public static void main(String[] args){
            //Instaciar um objeto
            Tecnico tecnico = new Tecnico();
            tecnico.nome = "André";
            tecnico.email = "andre@myassist.com";
            tecnico.telefone = "9999999999";

            System.out.println("Técnicos:");
            tecnico.exibirInformacoes();

            Tecnico tecnico2 = new Tecnico();
            tecnico2.nome = "Marcos";
            tecnico2.email = "marcos@myassist.com";
            tecnico2.telefone = "9999999999";

            //Exibe os dados usando o método sem retorno: exibirIformacoes
            tecnico2.exibirInformacoes();

            //Exibe os dados usando o método com retorno: exibirDados
            System.out.println(tecnico2.exibirDados());

            Scanner leitor = new Scanner(System.in);
            Tecnico t3 = new Tecnico();
            System.out.println("Informe o nome do técnico");

        }
}
