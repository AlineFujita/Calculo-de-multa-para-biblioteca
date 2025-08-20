import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Aline", 1);
        Item livro = new Item(100,"Metamorfose", LocalDate.of(2025, 8, 20));
        LocalDate dataDevolucaoReal = LocalDate.of(2025, 8, 27);
        GerenteEmprestimo gerente = new GerenteEmprestimo();
        gerente.devolve(usuario, livro, dataDevolucaoReal);

        System.out.println("Multa total de: " + usuario.getNome() + " R$: " + usuario.getMulta());
    }
}
