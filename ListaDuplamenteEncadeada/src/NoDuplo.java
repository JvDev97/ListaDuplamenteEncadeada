public class NoDuplo <T> {


private T conteudo;
private NoDuplo<T> NoProximo;
private NoDuplo<T> NoPrevio;

public NoDuplo(T conteudo) {
    this.conteudo = conteudo;

}
    public T getConteudo() {
        return conteudo;
    }

    public void setConteudo(T conteudo) {
        this.conteudo = conteudo;
    }

    public NoDuplo<T> getNoProximo() {
        return NoProximo;
    }

    public void setNoProximo(NoDuplo<T> NoProximo) {
        this.NoProximo = NoProximo;
    }

    public NoDuplo<T> getNoPrevio() {
        return NoPrevio;
    }

    public void setNoPrevio(NoDuplo<T> NoPrevio) {
        this.NoPrevio = NoPrevio;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "NoDuplo [conteudo=" + conteudo + "]";
    }

}
