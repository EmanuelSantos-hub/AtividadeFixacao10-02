public class IdadePessoa {

    // Atributos privados
    private String nome;
    private int idade;

    // Construtor
    public IdadePessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Getter e Setter para nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter e Setter para idade
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Método para verificar maioridade
    public void verificarMaiorIdade() {
        if (idade >= 18) {
            System.out.println(nome + " é maior de idade.");
        } else {
            System.out.println(nome + " é menor de idade.");
        }
    }
}
