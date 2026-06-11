import java.util.ArrayList;
import java.util.List;

class No {
    String nome;
    List<No> vizinhos;
    boolean visitado;

    public No(String nome) {
        this.nome = nome;
        this.vizinhos = new ArrayList<>();
        this.visitado = false;
    }

    public void adicionarVizinho(No vizinho) {
        vizinhos.add(vizinho);
    }
}

public class Grafos {

    public static void dfs(No no) {

        no.visitado = true;
        System.out.println(no.nome);

        for (No vizinho : no.vizinhos) {
            if (!vizinho.visitado) {
                dfs(vizinho);
            }
        }
    }

    public static void main(String[] args) {

        No A = new No("A");
        No B = new No("B");
        No C = new No("C");
        No D = new No("D");
        No E = new No("E");

        A.adicionarVizinho(B);
        A.adicionarVizinho(C);

        B.adicionarVizinho(D);
        B.adicionarVizinho(E);

        dfs(A);
    }
}