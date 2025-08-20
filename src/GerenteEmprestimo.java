import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class GerenteEmprestimo {
    public void devolve (Usuario usuario, Item item, LocalDate dataDevolucaoReal) {
        long diasAtraso = ChronoUnit.DAYS.between(item.getDataPrevistaDevolucao(), dataDevolucaoReal);

        if (diasAtraso > 0) {
            double multa = diasAtraso * 2.0;
            usuario.AdicionarMulta(multa);
            System.out.println("Atraso de: " + diasAtraso + " dias. Multa de: R$ " + multa );
        }
        else {
            System.out.println("Devolução dentro do prazo.");
        }
    }
}

