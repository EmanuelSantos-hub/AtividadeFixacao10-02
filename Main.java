public class Main {

    public static void main(String[] args) {

        // Testando IdadePessoa
        IdadePessoa pessoa = new IdadePessoa("Carlos", 17);
        pessoa.verificarMaiorIdade();

        System.out.println();

        // Testando Produto
        Produto produto = new Produto("Notebook", 3500.00);
        System.out.println("Preço original: R$ " + produto.getPreco());
        produto.aplicarDesconto(10);
        System.out.println("Preço com desconto: R$ " + produto.getPreco());

        System.out.println();

        // Testando Aluno11
        double[] notas = {8.5, 7.0, 9.0};
        Aluno aluno = new Aluno("Maria", notas);
        System.out.println("Média do aluno " + aluno.getNome() + ": " + aluno.calcularMedia());

        System.out.println();

        // Testando Livro
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis");
        livro.exibirDetalhes();
    }
}
