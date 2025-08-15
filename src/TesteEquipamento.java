public class TesteEquipamento {
    public static void main(String[] args){
        Cliente cliente = new Cliente();
        cliente.nome = "Astolfo";
        cliente.email = "astolfoitachino@gmail.com";
        cliente.telefone ="9564641234";
        Aparelho celular = new Aparelho();
        celular.marca = "Xiaomi";
        celular.modelo = "POCO X9";
        celular.numeroSerie = "696945411";
        celular.cliente = cliente;
        System.out.println("O celular " + celular.modelo + " pertence ao cliente " + celular.cliente.nome);
    }
}
