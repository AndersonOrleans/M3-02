import java.util.Date;

public class MainApp {
    public static void main(String[] args) {

        Cor prata = new Cor(1, "Cor prata");

        Marca toyota = new Marca(1, "Toyota");

        Modelo corolla = new Modelo(1, "Corolla", toyota, ECategoria.MEDIO, 150, ETipoCombustivel.FLEX);

        PessoaFisica cliente1 = new PessoaFisica(1, "Anderson Orleans", "48 98428-0000", "email@email.com", new Date(), "079.017.778-48", new Date());

        Veiculo veiculo1 = new Veiculo(1, "ABC-1234", "Revisado", cliente1, corolla, prata);

        OrdemServico osCliente1 = new OrdemServico(1, new Date(), veiculo1);

        Servico lavagem = new Servico(1, "Lavagem Completa", 80.0, ECategoria.MEDIO);
        Servico polimento = new Servico(2, "Polimento", 150.0, ECategoria.MEDIO);

        ItemOS item1 = new ItemOS(lavagem.getValor(), "Lavagem com shampoo", osCliente1, lavagem);
        ItemOS item2 = new ItemOS(polimento.getValor(), "Polimento manual", osCliente1, polimento);

        osCliente1.add(item1);
        osCliente1.add(item2);

        osCliente1.setDesconto(20.0);

        print(osCliente1);

    }

    public static void print(OrdemServico os) {
        System.out.println(ImpressaoOS.impressaoOS(os));
    }

}
