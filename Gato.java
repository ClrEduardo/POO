import org.w3c.dom.ls.LSOutput;

public class Gato {
    String nome;
    int qtdComidaDisponivel;
    boolean sono;
    String som;

    public Gato(String nome, int qtdComidaDisponivel, boolean sono) {
        this.nome = nome;
        this.qtdComidaDisponivel = qtdComidaDisponivel;
        this.sono = sono;

    }


    public void dormir() {
        System.out.println(nome + " comeu. Comida restante: " + qtdComidaDisponivel);
    }

    public void comer() {
        sono = false;
        System.out.println(nome + " não está com sono ");
    }

    public void miar(){
        som = "  Miauu";
        System.out.println(nome + som);
    }

}
