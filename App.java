public class App {

    public static void main(String[] args) {

        ListaDupla<Integer> lista = new ListaDupla<>();

        lista.inserir(5);
        lista.inserir(10);
        lista.inserir(15);
        lista.inserir(20);

        System.out.println(lista.toString());

        lista.exibirOrdemInversa();

        System.out.println(lista.buscar(20));
        System.out.println(lista.buscar(10));

        lista.retirar(20);

        System.out.println(lista.toString());

        lista.retirar(10);

        System.out.println(lista.toString());

        lista.liberar();

        System.out.println(lista.toString());
    }
}