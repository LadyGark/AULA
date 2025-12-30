import java.util.ArrayList;

public class GerenciadorDeVendas {
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void castrarCliente(Cliente c) {
        clientes.add(c);
    }

    public void listarClientes() {
        if (!clientes.isEmpty()) {
            for (Cliente c : clientes) {
                IO.println(c.toString());
            }
        }
    }
    public void cadastrarProduto(Produto p) {
        produtos.add(p);
    }

    public void listarProdutos(){
        if (!produtos.isEmpty()){
            for (Produto p: produtos){
                IO.println(p.toString());
            }
        }
    }
    nbjkhvh

    }