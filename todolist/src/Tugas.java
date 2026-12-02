
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

public class Tugas {

    public static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private int id;
    private String mataKuliah;
    private String judul;
    private LocalDate deadline;
    private String status;

    public Tugas(int id, String mataKuliah, String judul,
                 LocalDate deadline, String status) {
        this.id = id;
        this.mataKuliah = mataKuliah;
        this.judul = judul;
        this.deadline = deadline;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public void setMataKuliah(String mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Object[] toRow() {
        return new Object[]{
                id,
                mataKuliah,
                judul,
                deadline.format(FORMAT),
                status
        };
    }
}
