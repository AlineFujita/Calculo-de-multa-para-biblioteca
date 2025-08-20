public class Usuario {
    private String nome;
    private int id;
    private double multa;

    public Usuario(String nome, int id) {
        this.nome = nome;
        this.id = id;
        this.multa = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public double getMulta() {
        return multa;
    }

    public void AdicionarMulta(double valor) {
        this.multa += valor;
    }

}
