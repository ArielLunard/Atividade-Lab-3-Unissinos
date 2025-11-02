public class Loja {
    private String nome; //-------------------|Loja do Shopping
    private int    quantidadeFuncionarios; //-|Quantidade de Funcionaros da Loja
    private double salarioBaseFuncionario; //-|Salario Base dos Funcionarios da Loja
    private Endereco endereco; //-------------|Endereço da loja
    private Data dataFundacao; //-------------|Data de fundação de loja

    // Seta Objeto para criação
    public Loja(String nome, int quantidadeFuncionarios, double salarioBaseFuncionario, Endereco endereco, Data dataFundacao) {
        this.nome                   = nome; //-------------------|Seta o nome da loja
        this.quantidadeFuncionarios = quantidadeFuncionarios; //-|Seta a quantidade de funcionarios
        this.salarioBaseFuncionario = salarioBaseFuncionario; //-|Seta Salário base dos Funcionarios
        this.endereco               = endereco; //---------------|Seta o endereço da Loja
        this.dataFundacao           = dataFundacao; //-----------|Seta a data de fundação
    }

    // Valores Default do Objeto
    public Loja(String nome, int quantidadeFuncionarios, Endereco endereco, Data dataFundacao) {
        this(nome, quantidadeFuncionarios, -1, endereco, dataFundacao);
    }

    // Retorna o Valor "Nome" da loja
    public String getNome() {
        return nome;
    }

    // Seta o Valor "Nome" da loja
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Retorna o Valor "Qtd Funcionarios" da loja
    public int getQuantidadeFuncionarios() {
        return quantidadeFuncionarios;
    }
    // Seta o Valor "Qtd Funcionarios" da loja
    public void setQuantidadeFuncionarios(int quantidadeFuncionarios) {
        this.quantidadeFuncionarios = quantidadeFuncionarios;
    }

    // Retorna o Valor "Salário Base" da loja
    public double getSalarioBaseFuncionario() {
        return salarioBaseFuncionario;
    }

    // Seta o Valor "Salário Base" da loja
    public void setSalarioBaseFuncionario(double salarioBaseFuncionario) {
        this.salarioBaseFuncionario = salarioBaseFuncionario;
    }

    // Retorna o Valor "Endereço" da loja
    public Endereco getEndereco() { return endereco; }

    // Seta o Valor "Endereço" da loja
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    // Retorna o Valor "Data de Fundação" da loja
    public Data getDataFundacao() { return dataFundacao; }

    // Seta o Valor "Data de Fundação" da loja
    public void setDataFundacao(Data dataFundacao) { this.dataFundacao = dataFundacao; }

    // Modifica o Retorno do Objeto quando Solicitado
    @Override
    public String toString() {
        return "Loja [Nome: " + nome + ", Funcionários: " + quantidadeFuncionarios + ", Salário Base: " + (salarioBaseFuncionario == -1 ? "Não definido" : salarioBaseFuncionario) + ", Endereço: " + endereco + ", Fundação: " + dataFundacao + "]";
    }

    // Executa o Metodo de calculo de gasto com Salario Base
    public double gastosComSalario() {
        if (salarioBaseFuncionario == -1) {
            return -1;
        }
        return quantidadeFuncionarios * salarioBaseFuncionario;
    }

    // Tamanho da Loja baseado na quantidade de funcionarios
    public char tamanhoDaLoja() {
        if (quantidadeFuncionarios < 10) {
            return 'P';
        } else if (quantidadeFuncionarios <= 30) {
            return 'M';
        } else {
            return 'G';
        }
    }
}