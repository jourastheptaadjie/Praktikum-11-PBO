
import java.io.*;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CsvStorage {

    public static List<Tugas> load(File file) throws IOException {
        List<Tugas> data = new ArrayList<>();

        if (!file.exists()) {
            return data;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String baris = br.readLine(); // Lewati header

            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] kolom = baris.split(",", -1);

                    if (kolom.length != 5) {
                        throw new IllegalArgumentException("Kolom tidak sesuai");
                    }

                    int id = Integer.parseInt(kolom[0]);
                    String mk = kolom[1];
                    String judul = kolom[2];
                    LocalDate deadline = LocalDate.parse(kolom[3]);
                    String status = kolom[4];

                    data.add(new Tugas(id, mk, judul, deadline, status));

                } catch (RuntimeException e) {
                    System.out.println("Baris dilewati: " + e.getMessage());
                }
            }
        }

        return data;
    }

    public static void save(File file, List<Tugas> data) throws IOException {
        File folder = file.getParentFile();

        if (folder != null) {
            Files.createDirectories(folder.toPath());
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("id,mata_kuliah,judul,deadline,status");
            bw.newLine();

            for (Tugas tugas : data) {
                bw.write(
                        tugas.getId() + "," +
                        tugas.getMataKuliah() + "," +
                        tugas.getJudul() + "," +
                        tugas.getDeadline() + "," +
                        tugas.getStatus()
                );

                bw.newLine();
            }
        }
    }
}
