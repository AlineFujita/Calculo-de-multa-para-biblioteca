import java.time.LocalDate;

public class Item {
    public int id;
    public String titulo;
    private LocalDate dataPrevistaDevolucao;

    public Item(int id, String titulo, LocalDate dataPrevistaDevolucao) {
        this.id = id;
        this.titulo = titulo;
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }
}
