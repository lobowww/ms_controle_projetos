package enums;

public enum StatusProjeto {

    ANALISE(1, "Em Análise"),
    ANDAMENTO(2, "Em Andamento"),
    FINALIZADO(3, "Finalizado"),
    RECUSADO(4, "Recusado");

    private int codigo;
    private String descricao;

    private StatusProjeto(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public static StatusProjeto toEnum(Integer codigo) {
        if (codigo == null) {
            return null;
        }

        for (StatusProjeto x : StatusProjeto.values()) {
            if (codigo.equals(x.getCodigo())) {
                return x;
            }
        }

        throw new IllegalArgumentException("Código inválido: " + codigo);
    }
}
