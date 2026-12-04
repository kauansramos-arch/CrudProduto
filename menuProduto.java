/*
 * Garçom:
 *
 * Classe MenuProdutos
 * Interface de usuário via Terminal (console). Exibe o menu de opções,
 * lê os dados digitados pelo usuário com Scanner e chama o ProdutoDAO.
 */


import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class menuProduto {

    static Scanner teclado = new Scanner(System.in);
    static ProdutoDAO dao = new ProdutoDAO();

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println();
            System.out.println("=== PRODUTOS - EMPRESA A ===");
            System.out.println("1-Cadastrar  2-Listar  3-Alterar  4-Excluir  0-Sair");
            System.out.println("5-Buscar por codigo  6-Estoque baixo  7-Valor total");

            opcao = lerInteiro("Opcao: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrar();
                        break;

                    case 2:
                        listar();
                        break;

                    case 3:
                        alterar();
                        break;

                    case 4:
                        excluir();
                        break;

                    case 5:
                        buscarPorCodigo();
                        break;

                    case 6:
                        listarEstoqueBaixo();
                        break;

                    case 7:
                        valorTotalEstoque();
                        break;

                    case 0:
                        System.out.println("Fim do programa.");
                        break;

                    default:
                        System.out.println("Opcao invalida.");
                }

            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    static void cadastrar() throws SQLException {
        String codigo = lerTexto("Codigo: ");
        String descricao = lerTexto("Descricao: ");
        double preco = lerDecimal("Preco (R$): ");
        int estoque = lerInteiro("Estoque: ");

        Produto p = new Produto(0, codigo, descricao, preco, estoque);
        dao.inserir(p);

        System.out.println("Produto cadastrado!");
    }

    static void listar() throws SQLException {
        List<Produto> produtos = dao.listar();

        System.out.println(
            String.format("%-4s %-9s %-28s %10s %8s",
                "ID", "Codigo", "Descricao", "Preco", "Estoque")
        );

        for (Produto p : produtos) {
            System.out.printf("%-4d %-9s %-28s %10.2f %8d%n",
                p.getId(),
                p.getCodigo(),
                p.getDescricao(),
                p.getPreco(),
                p.getEstoque()
            );
        }

        System.out.println(produtos.size() + " produto(s).");
    }

    static void alterar() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String descricao = lerTexto("Nova descricao: ");
        double preco = lerDecimal("Novo preco (R$): ");
        int estoque = lerInteiro("Novo estoque: ");

        Produto p = new Produto(id, "", descricao, preco, estoque);

        if (dao.atualizar(p) > 0) {
            System.out.println("Produto alterado!");
        } else {
            System.out.println("Nenhum produto com o ID " + id + ".");
        }
    }

    static void excluir() throws SQLException {
        int id = lerInteiro("ID do produto: ");
        String resposta = lerTexto("Tem certeza? (S/N) ");

        if (resposta.equalsIgnoreCase("S")) {
            if (dao.excluir(id) > 0) {
                System.out.println("Produto excluido!");
            } else {
                System.out.println("Nenhum produto com o ID " + id + ".");
            }
        }
    }

    static void buscarPorCodigo() throws SQLException {
        String codigo = lerTexto("Codigo do produto: ");
        Produto p = dao.buscarPorCodigo(codigo);

        if (p != null) {
            System.out.printf("%s - %s | R$ %.2f | estoque %d%n",
                p.getCodigo(), p.getDescricao(), p.getPreco(), p.getEstoque());
        } else {
            System.out.println("Produto nao encontrado.");
        }
    }

    static void listarEstoqueBaixo() throws SQLException {
        int limite = lerInteiro("Limite de estoque: ");
        List<Produto> produtos = dao.listarEstoqueBaixo(limite);

        for (Produto p : produtos) {
            System.out.printf("%s (%d) - %s%n",
                p.getCodigo(), p.getEstoque(), p.getDescricao());
        }

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
        }
    }

    static void valorTotalEstoque() throws SQLException {
        double total = dao.valorTotalEstoque();
        System.out.printf("Valor total do estoque: R$ %.2f%n", total);
    }

    // Metodos de leitura: leem uma linha inteira e convertem

    static String lerTexto(String pergunta) {
        System.out.print(pergunta);
        return teclado.nextLine().trim();
    }

    static int lerInteiro(String pergunta) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(pergunta));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro.");
            }
        }
    }

    static double lerDecimal(String pergunta) {
        while (true) {
            try {
                return Double.parseDouble(
                    lerTexto(pergunta).replace(',', '.')
                );
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero, por exemplo 37,50.");
            }
        }
    }
}