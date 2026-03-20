public class ListaDupla<T> {

    private NoListaDupla<T> primeiro;

    public ListaDupla() {
        primeiro = null;
    }

    public NoListaDupla<T> getPrimeiro() {
        return primeiro;
    }

    public void inserir(T valor) {

        NoListaDupla<T> novo = new NoListaDupla<>();

        novo.setInfo(valor);
        novo.setProximo(primeiro);
        novo.setAnterior(null);

        if (primeiro != null) {
            primeiro.setAnterior(novo);
        }

        primeiro = novo;
    }

    public NoListaDupla<T> buscar(T valor) {

        NoListaDupla<T> busc = primeiro;

        while (busc != null) {

            if (busc.getInfo().equals(valor)) {
                return busc;
            }

            busc = busc.getProximo();
        }

        return null;
    }

    public void retirar(T valor) {

        NoListaDupla<T> anterior = null;
        NoListaDupla<T> atual = primeiro;

        while (atual != null) {

            if (atual.getInfo().equals(valor)) {

                if (anterior == null) {
                    primeiro = atual.getProximo();

                    if (primeiro != null) {
                        primeiro.setAnterior(null);
                    }

                } else {

                    anterior.setProximo(atual.getProximo());

                    if (atual.getProximo() != null) {
                        atual.getProximo().setAnterior(anterior);
                    }
                }

                atual.setAnterior(null);
                atual.setProximo(null);

                return;
            }

            anterior = atual;
            atual = atual.getProximo();
        }
    }

    public void exibirOrdemInversa() {

        NoListaDupla<T> atual = primeiro;

        if (atual == null) {
            return;
        }

        while (atual.getProximo() != null) {
            atual = atual.getProximo();
        }

        while (atual != null) {
            System.out.print(atual.getInfo() + " ");
            atual = atual.getAnterior();
        }

        System.out.println();
    }

    public void liberar() {

        NoListaDupla<T> atual = primeiro;

        while (atual != null) {

            NoListaDupla<T> prox = atual.getProximo();

            atual.setAnterior(null);
            atual.setProximo(null);

            atual = prox;
        }

        primeiro = null;
    }

    public String toString() {

        StringBuilder strin = new StringBuilder();
        NoListaDupla<T> atual = primeiro;

        while (atual != null) {

            strin.append(atual.getInfo());

            if (atual.getProximo() != null) {
                strin.append(",");
            }

            atual = atual.getProximo();
        }

        return strin.toString();
    }
}