//Sophia Ferreira Aggarwal e Gillia Lima Silveira
import java.util.ArrayList;
import java.util.Scanner;

enum StatusPedido{ //enum (abreviação de enumeration, q significa enumeração ou lista de opções. é uma lista de valores fixos
    REALIZADO,
    EM_PREPARO,
    EM_ENTREGA,
    ENTREGUE; 
}


class Pedido{
    private Cliente cliente;//Tipo nomeDaVariavel
    //variável chamada "cliente"que guarda um objeto do tipo Cliente. ex: int idade; string nome;
    private Entregador entregador; 
    private StatusPedido status;
    private Restaurante restaurante;
    private ArrayList<ItemPedido> itens; //lista de itens do pedido
    private double valorTotal;



    public Pedido(Cliente cliente, Restaurante restaurante){
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.status = StatusPedido.REALIZADO; //quando o pedido é criado, ele já tem um status, que é REALIZADO
        this.itens = new ArrayList<>();
        this.valorTotal = 0.0;
    }

    public void atribuirEntregador(Entregador e){
        this.entregador = e;
    }

    public void adicionarItem(ItemPedido item){
        itens.add(item);
        valorTotal += item.getValor(); //atualiza o valor total do pedido
    }

    public void mostrarStatus(){
        System.out.println("Status do pedido: " + status);
    }

    public void atualizarStatus(StatusPedido novoStatus){
        this.status = novoStatus;
    }

    public void resumoDoPedido(){
        System.out.println("Resumo do pedido:");
        System.out.println("Cliente: " + cliente.nome);
        System.out.println("Restaurante: " + restaurante.nome);
        System.out.println("Status: " + status);
 

        if(entregador != null){
            System.out.println("Entregador: " + entregador.nome);
        } else {
            System.out.println("Entregador: Ainda não atribuído");
        }

        System.out.println();
    }

}

class ItemPedido{
    private String descricao;
    private double valor;

    public ItemPedido(String descricao, double valor){
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao(){
        return descricao;
    }

    public double getValor(){
        return valor;
    }
}

abstract class Usuario{ //abstract é para não poder criar objetos diretamente. 
    //se usuario fosse uma classe normal, eu poderia criar um objeto do tipo Usuario, o que não faz sentido, pq Usuario é um conceito geral. O que faz sentido é criar objetos do tipo Cliente, Entregador ou Restaurante, que são tipos específicos de Usuario.
    protected String nome;
    protected int id;
    protected String email;

    public Usuario(String nome, int id, String email){
        this.nome = nome;
        this.id = id;
        this.email = email;
    }

    public abstract void visualizarPerfil();

}

class Cliente extends Usuario{

    public Cliente(String nome, int id, String email){
        super(nome, id, email);
    }

    @Override//sobescrever um método da classe pai
    public void visualizarPerfil(){
        //qualquer classe que herdar de Usuario é obrigada a criar esse método, pq ele é abstrato.
        //se não usar, o java vai dar erro na hora de compilar
        System.out.println("Perfil do cliente:");
        System.out.println("Nome: "+nome);
        System.out.println("ID: "+id);
        System.out.println("Email: "+email+"\n");
}
}


class Entregador extends Usuario{
    private String meioDeTransporte;
    private boolean statusDisponivel;

    public Entregador(String nome, int id, String email, String meioDeTransporte){
        super(nome, id, email);
        this.meioDeTransporte = meioDeTransporte;
        this.statusDisponivel = true;
    }

    @Override
    public void visualizarPerfil(){
        System.out.println("Perfil do Entregador:");
        System.out.println("Nome: " + nome);
        System.out.println("ID: " + id);
        System.out.println("Email: " + email);
        System.out.println("Meio de Transporte: " + meioDeTransporte);
        System.out.println("Disponivel: " + (statusDisponivel ? "Sim\n" : "Não\n")+"\n");

}
}

class Restaurante extends Usuario{
    private String nomeFantasia;
    private ArrayList<ItemPedido> cardapio; //lista dinamica que cresce conforme eu vou adicionando itens.
    //cardapio com o listas de coisas que o restaurante oferece 
    public Restaurante(String nome, int id, String email, String nomeFantasia){
        super(nome, id, email);
        this.nomeFantasia = nomeFantasia;
        this.cardapio = new ArrayList<>();
    }

    public void adicionarItemCardapio(ItemPedido item){
        cardapio.add(item);
    }

    public void listarCardapio(){
        System.out.println("Cardapio do restaurante "+nomeFantasia+":\n");
        
        for(ItemPedido item : cardapio){
            System.out.println(item.getDescricao()+" - R$"+item.getValor());
        }
    }
    
    @Override
    public void visualizarPerfil(){
        System.out.println("Perfil do Restaurante:");
        System.out.println("Nome: " + nome);
        System.out.println("ID: " + id);
        System.out.println("Email: " + email);
        System.out.println("Nome Fantasia: "+nomeFantasia+"\n");

    }

}

class SistemaDelivery{
    private ArrayList<Cliente> clientes;
    private ArrayList<Entregador> entregadores;
    private ArrayList<Restaurante> restaurantes;
    private ArrayList<Pedido> pedidos;


    public SistemaDelivery(){
        this.clientes = new ArrayList<>();
        this.entregadores = new ArrayList<>();
        this.restaurantes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public void cadastrarCliente(Cliente cliente){
        clientes.add(cliente);
    }

    public void cadastrarEntregador(Entregador entregador){
        entregadores.add(entregador);
    }

    public void cadastrarRestaurante(Restaurante restaurante){
        restaurantes.add(restaurante);
    }

    public void cadastrarPedido(Pedido pedido){
        pedidos.add(pedido);
    }

    public void listarPedidos(){
        for(Pedido pedido : pedidos){
            pedido.resumoDoPedido();
        }
    }

    public Cliente buscarClientePorId(int id){
    for(Cliente cliente : clientes){
        if(cliente.id == id){
            return cliente;
        }
    }
    return null; //se n encontrar nenhum 
}

    public Restaurante buscarRestaurantePorId(int id){
        for(Restaurante restaurante : restaurantes){
            if(restaurante.id == id){
                return restaurante;
            }
        }
        return null;
    }

    public Entregador buscarEntregadorPorId(int id){
    for(Entregador entregador : entregadores){
        if(entregador.id == id){
            return entregador;
        }
    }
    return null;
}

}


public class Mainn{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        SistemaDelivery sistema = new SistemaDelivery();

        int opcao = 0;

        while(opcao != 6){
            System.out.println("=== MENU DELIVERY ===");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Cadastrar restaurante");
            System.out.println("3. Cadastrar entregador");
            System.out.println("4. Criar pedido");
            System.out.println("5. Listar pedidos");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao){

                case 1:
                    System.out.println("Digite o nome do cliente:");
                    String nomeCliente = sc.nextLine();

                    System.out.println("Digite o id do cliente:");
                    int idCliente = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o email do cliente:");
                    String emailCliente = sc.nextLine();

                    Cliente novoCliente = new Cliente(nomeCliente, idCliente, emailCliente);
                    sistema.cadastrarCliente(novoCliente);

                    System.out.println("Cliente cadastrado com sucesso!\n");
                    break;

                case 2:
                    System.out.println("Digite o nome do restaurante:");
                    String nomeRestaurante = sc.nextLine();

                    System.out.println("Digite o id do restaurante:");
                    int idRestaurante = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o email do restaurante:");
                    String emailRestaurante = sc.nextLine();

                    System.out.println("Digite o nome fantasia:");
                    String nomeFantasia = sc.nextLine();

                    Restaurante novoRestaurante = new Restaurante(nomeRestaurante, idRestaurante, emailRestaurante, nomeFantasia);
                    sistema.cadastrarRestaurante(novoRestaurante);

                    System.out.println("Restaurante cadastrado com sucesso!\n");
                    break;

                case 3:
                    System.out.println("Digite o nome do entregador:");
                    String nomeEntregador = sc.nextLine();

                    System.out.println("Digite o id do entregador:");
                    int idEntregador = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o email do entregador:");
                    String emailEntregador = sc.nextLine();

                    System.out.println("Digite o meio de transporte:");
                    String transporte = sc.nextLine();

                    Entregador novoEntregador = new Entregador(nomeEntregador, idEntregador, emailEntregador, transporte);
                    sistema.cadastrarEntregador(novoEntregador);

                    System.out.println("Entregador cadastrado com sucesso!\n");
                    break;

                case 4:
                    System.out.println("Digite o ID do cliente:");
                    int idClientePedido = sc.nextInt();

                    System.out.println("Digite o ID do restaurante:");
                    int idRestaurantePedido = sc.nextInt();

                    System.out.println("Digite o ID do entregador:");
                    int idEntregadorPedido = sc.nextInt();
                    sc.nextLine();

                    Cliente clientePedido = sistema.buscarClientePorId(idClientePedido);
                    Restaurante restaurantePedido = sistema.buscarRestaurantePorId(idRestaurantePedido);
                    Entregador entregadorPedido = sistema.buscarEntregadorPorId(idEntregadorPedido);

                    if(clientePedido == null || restaurantePedido == null || entregadorPedido == null){
                        System.out.println("Cliente, restaurante ou entregador nao encontrado.\n");
                    } else {
                        Pedido novoPedido = new Pedido(clientePedido, restaurantePedido);
                        novoPedido.atribuirEntregador(entregadorPedido);

                        sistema.cadastrarPedido(novoPedido);

                        System.out.println("Pedido criado com sucesso!\n");
                    }
                    break;

                case 5:
                    sistema.listarPedidos();
                    break;

                case 6:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida.\n");
            }
        }

        sc.close();
    }
}