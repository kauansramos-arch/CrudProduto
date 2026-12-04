/*
 * A Comanda / O Prato:
 * 
 * Classe Produto (Modelo)
 * Serve como molde para representar um produto no sistema, guardando seus dados
 * (id, código, descrição, preço e estoque) e fornecendo getters e setters.
 */


public class Produto {
    
    // Atributos: uma variavel para cada da tabela produto
    private int id;
    private String codigo;
    private String descricao;
    private double preco;
    private int estoque;

    // Construtor: cria um produto ja com os dados
    public Produto(int id, String codigo, String descricao, double preco, int estoque) {
        this.id = id;
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.estoque = estoque;
    }
    // Getters: devolvem os valores
    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getDescricao() { return descricao; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    // Setters: alteram os valores
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setEstoque(int estoque) { this.estoque = estoque; }
 
}