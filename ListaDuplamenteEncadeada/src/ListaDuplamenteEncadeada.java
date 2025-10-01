public class ListaDuplamenteEncadeada <T>{

    private NoDuplo<T> primeiroNo;
    private NoDuplo<T> ultimoNo;
    private int tamanhoLista ;


    public ListaDuplamenteEncadeada() {
        this.primeiroNo = null;
        this.ultimoNo = null;
        this.tamanhoLista = 0;
    }

    private NoDuplo<T> getNo(int index){
        NoDuplo<T> noAuxiliar = primeiroNo;
        for (int i = 0; (i < index) && (noAuxiliar != null); i++) {
            noAuxiliar = noAuxiliar.getNoProximo();
        }
        return noAuxiliar;
    }

    public T get(int index){
        return this.getNo(index).getConteudo();
    }

    public void add(T elemento){
        NoDuplo<T> novoNo = new NoDuplo<>(elemento);
        if(tamanhoLista == 0){
            primeiroNo = novoNo;
            ultimoNo = novoNo;
        } else {
            novoNo.setNoPrevio(ultimoNo);
            ultimoNo.setNoProximo(novoNo);
            ultimoNo = novoNo;
        }
        tamanhoLista++;
    }

    public void add(int index, T elemento){
        NoDuplo<T> noAuxiliar = getNo(index);
        NoDuplo<T> novoNo = new NoDuplo<>(elemento);
        if(novoNo != null){
            if(index == 0){
                novoNo.setNoProximo(primeiroNo);
                primeiroNo.setNoPrevio(novoNo);
                primeiroNo = novoNo;
            } else if(index == tamanhoLista){
                ultimoNo.setNoProximo(novoNo);
                novoNo.setNoPrevio(ultimoNo);
                ultimoNo = novoNo;
            } else {
                NoDuplo<T> noPrevio = noAuxiliar.getNoPrevio();
                novoNo.setNoProximo(noAuxiliar);
                novoNo.setNoPrevio(noPrevio);
                noPrevio.setNoProximo(novoNo);
                noAuxiliar.setNoPrevio(novoNo);
            }
            tamanhoLista++;
        }
    }

    public void remove(int index){
        if(index == 0){
            primeiroNo = primeiroNo.getNoProximo();
            if(primeiroNo != null){
                primeiroNo.setNoPrevio(null);
            }
        } else if(index == tamanhoLista -1){
            ultimoNo = ultimoNo.getNoPrevio();
            if(ultimoNo != null){
                ultimoNo.setNoProximo(null);
            }
        } else {
            NoDuplo<T> noAuxiliar = getNo(index);
            NoDuplo<T> noPrevio = noAuxiliar.getNoPrevio();
            NoDuplo<T> noProximo = noAuxiliar.getNoProximo();
            noPrevio.setNoProximo(noProximo);
            noProximo.setNoPrevio(noPrevio);
        }
        tamanhoLista--;
        if(tamanhoLista == 0){
            primeiroNo = null;
            ultimoNo = null;
        }
    }

    @Override
    public String toString() {
        String strRetorno = "";
        NoDuplo<T> noAuxiliar = primeiroNo;
        for (int i = 0; i < tamanhoLista; i++) {
            strRetorno += "[No{conteudo=" + noAuxiliar.getConteudo() + "}]--->";
            noAuxiliar = noAuxiliar.getNoProximo();
        }
        strRetorno += "null";
        return strRetorno;
    }
    

    public int size() {
        return tamanhoLista;
    }

}
