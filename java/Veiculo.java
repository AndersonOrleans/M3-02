public class Veiculo implements IDados {
    private int id;
    private String placa;
    private String observacao;
    private Cliente cliente;
    private Modelo modelo;
    private Cor cor;


    public Veiculo() {

    }

    public Veiculo(String placa) {
        this.placa = placa;
    }

    public Veiculo(int id, String placa, String observacao, Cliente cliente, Modelo modelo, Cor cor) {
        this.id = id;
        this.placa = placa;
        this.observacao = observacao;
        this.cliente = cliente;
        this.modelo = modelo;
        this.cor = cor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
        if (cliente != null && !cliente.getVeiculos().contains(this)) {
            cliente.adicionarVeiculo(this);
        }
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

    public Cor getCor() {
        return cor;
    }

    public void setCor(Cor cor) {
        this.cor = cor;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "id=" + id +
                ", placa='" + placa + '\'' +
                ", observacao='" + observacao + '\'' +
                ", cliente=" + cliente +
                ", modelo=" + modelo +
                ", cor=" + cor +
                '}';
    }

    @Override
    public String getDados() {
        return "";
    }

    @Override
    public String getDados(String observacao) {
        return "";
    }
}
