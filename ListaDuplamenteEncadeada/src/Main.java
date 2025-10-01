public class Main {

    public static void main(String[] args) {
        ListaDuplamenteEncadeada<String> lista = new ListaDuplamenteEncadeada<>();

        lista.add("Conteudo 1");
        lista.add("Conteudo 2");
        lista.add("Conteudo 3");
        lista.add("Conteudo 4");
        System.out.println(lista);

        lista.add(0, "Conteudo 0");
        System.out.println(lista);

        lista.add(2, "Conteudo 1.5");
        System.out.println(lista);

        lista.remove(1);
        System.out.println(lista);

        lista.remove(3);
        System.out.println(lista);

        lista.remove(0);
        System.out.println(lista);

        System.out.println("Tamanho da lista: " + lista.size());

        System.out.println("Conteudo do no 2: " + lista.get(2));
    }



}
