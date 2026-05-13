import java.util.List;

class FilaAtendimentoIterator implements IteratorSenha {

    private List<SenhaAtendimento> senhas;
    private int posicao = 0;

    public FilaAtendimentoIterator(List<SenhaAtendimento> senhas) {
        this.senhas = senhas;
    }

    @Override
    public boolean temProximo() {
        return posicao < senhas.size();
    }

    @Override
    public SenhaAtendimento proximo() {
        return senhas.get(posicao++);
    }
}