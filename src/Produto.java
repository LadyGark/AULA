import javax.annotation.processing.Generated;

public class Produto {
    private int id;
    private String nome;
    private float preço;
    private int quantidade;

    public Produto(int id, String nome, float preço, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.preço = preço;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPreço() {
        return preço;
    }

    public void setPreço(float preço) {
        this.preço = preço;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

}
