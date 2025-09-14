public class Paciente {
    private static int contador = 1;

    private int id;
    private String nome;
    private int idade;
    private String sintoma;

    public Paciente(String nome, int idade, String sintoma) {
        this.id = contador;
        contador++;
        this.nome = nome;
        this.idade = idade;
        this.sintoma = sintoma;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    public int getIdade() {
        return idade;
    }

    public void setSintoma(String sintoma) {
        this.sintoma = sintoma;
    }
    public String getSintoma() {
        return sintoma;
    }

    // Método de exibição (não sobrescrever toString)
    public String exibirInfo() {
        return "ID: " + id + " | Nome: " + nome + " | Idade: " + idade + " | Sintoma: " + sintoma;
    }
}
