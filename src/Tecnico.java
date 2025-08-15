public class Tecnico
{
    String nome;
    String telefone;
    String email;

    //Método sem retorno
    void exibirInformacoes()
    {
        System.out.println("-----------------");
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email: " + email);
    }
    //Método com retorno com concatenação
    String exibirDados()
    {
        String texto = "\n-----------------";
        texto += "\nNome: " + nome;
        texto += "\nTelefone: " + telefone;
        texto += "\nEmail: " + email;
        return texto;
    }
    String exibirDados2() {
        return "\n-------------"
                + "\nNome: " + nome
                + "\nTelefone: " + telefone
                + "\nEmail: " + email;
    }
    void cadastrarNome(String name, String tele, String emailT){
        nome = name;
        telefone = tele;
        email = emailT;
        }
}
