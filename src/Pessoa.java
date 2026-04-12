public class Pessoa {
  protected     String nome;
  protected int idade;

    public Pessoa(String nome, int idade) {

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = "Carlos";
    }

    public int getIdade() {
        return idade;

    }

    public void setIdade(int idade) {
        this.idade = 40;
    }

    public void apresentar(){
      System.out.println("Nome: " + this.getNome());
        System.out.println("Idade: "+ this.getIdade());
  }
}
