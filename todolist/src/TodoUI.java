import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class TodoUI extends JFrame implements TableCellRenderer {
    private static final Color BG = new Color(245, 247, 251), NAVY = new Color(35, 49, 79);
    private static final Color BLUE = new Color(67, 112, 220), TEXT = new Color(55, 65, 81);
    private static final Color MUTED = new Color(120, 130, 148), BORDER = new Color(226, 231, 239);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[] { "ID", "MATA KULIAH", "JUDUL TUGAS", "DEADLINE", "STATUS" }, 0);
    private final DefaultTableCellRenderer headerRend = new DefaultTableCellRenderer();
    private final DefaultTableCellRenderer cellRend = new DefaultTableCellRenderer();
    private final JTable table = new JTable(model);
    private final JTextField txtMk = new JTextField(), txtJudul = new JTextField(), txtDeadline = new JTextField();
    private final JComboBox<String> cmbStatus = new JComboBox<>(new String[] { "Belum", "Proses", "Selesai" });
    private final JLabel lblTotal = new JLabel("0"), lblBelum = new JLabel("0"), lblProses = new JLabel("0"),
            lblSelesai = new JLabel("0");
    private final JButton btnTambah = tombol("Tambah", BLUE, Color.WHITE),
            btnUbah = tombol("Ubah", new Color(235, 241, 255), BLUE),
            btnHapus = tombol("Hapus", new Color(255, 237, 237), new Color(190, 65, 65)),
            btnBersih = tombol("Bersihkan", new Color(242, 244, 248), TEXT),
            btnSimpan = tombol("Simpan CSV", NAVY, Color.WHITE);

    public TodoUI() {
        setTitle("To-Do List Kuliah");
        setSize(1080, 760);
        setMinimumSize(new Dimension(880, 620));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        buatTampilan();
    }

    private void buatTampilan() {
        JPanel halaman = new JPanel(new BorderLayout(0, 18));
        halaman.setBackground(BG);
        halaman.setBorder(new EmptyBorder(22, 26, 22, 26));
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JPanel jp = new JPanel();
        jp.setOpaque(false);
        jp.setLayout(new BoxLayout(jp, BoxLayout.Y_AXIS));
        JLabel judul = new JLabel("To-Do List Kuliah");
        judul.setFont(new Font("SansSerif", Font.BOLD, 25));
        judul.setForeground(NAVY);
        JLabel sub = new JLabel("Aturlah tugas kuliahmu woi!");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        sub.setForeground(MUTED);
        jp.add(judul);
        jp.add(Box.createVerticalStrut(5));
        jp.add(sub);
        JLabel tanggal = new JLabel(LocalDate.now().toString());
        tanggal.setFont(new Font("SansSerif", Font.BOLD, 13));
        tanggal.setForeground(MUTED);
        header.add(jp, BorderLayout.WEST);
        header.add(tanggal, BorderLayout.EAST);
        JPanel ring = new JPanel(new GridLayout(1, 4, 12, 0));
        ring.setOpaque(false);
        ring.add(kartu("Total Tugas", lblTotal, BLUE));
        ring.add(kartu("Belum", lblBelum, new Color(220, 150, 55)));
        ring.add(kartu("Proses", lblProses, new Color(75, 145, 205)));
        ring.add(kartu("Selesai", lblSelesai, new Color(55, 160, 115)));
        JPanel atas = new JPanel(new BorderLayout(0, 16));
        atas.setOpaque(false);
        atas.add(header, BorderLayout.NORTH);
        atas.add(ring, BorderLayout.SOUTH);

        JPanel form = panelPutih();
        form.setLayout(new BorderLayout());
        JPanel formBody = new JPanel();
        formBody.setOpaque(false);
        formBody.setLayout(new BoxLayout(formBody, BoxLayout.Y_AXIS));
        formBody.setBorder(new EmptyBorder(20, 20, 24, 20));
        JLabel ft = new JLabel("Tambah / Edit Tugas");
        ft.setFont(new Font("SansSerif", Font.BOLD, 16));
        ft.setForeground(NAVY);
        ft.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBody.add(ft);
        formBody.add(Box.createVerticalStrut(14));
        tambahField(formBody, "Mata Kuliah", txtMk);
        tambahField(formBody, "Judul Tugas", txtJudul);
        tambahField(formBody, "Deadline (dd-MM-yyyy)", txtDeadline);
        JLabel sl = label("Status");
        sl.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBody.add(sl);
        formBody.add(Box.createVerticalStrut(5));
        cmbStatus.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cmbStatus.setBackground(Color.WHITE);
        cmbStatus.setBorder(BorderFactory.createLineBorder(BORDER));
        cmbStatus.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        cmbStatus.setPreferredSize(new Dimension(0, 34));
        cmbStatus.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBody.add(cmbStatus);
        formBody.add(Box.createVerticalStrut(16));

        btnTambah.setAlignmentX(Component.LEFT_ALIGNMENT);
        formBody.add(btnTambah);
        formBody.add(Box.createVerticalStrut(8));
        formBody.add(barisTombol(btnUbah, btnHapus));
        formBody.add(Box.createVerticalStrut(8));
        formBody.add(barisTombol(btnBersih, btnSimpan));
        formBody.add(Box.createVerticalGlue());

        JScrollPane formScroll = new JScrollPane(formBody);
        formScroll.setBorder(BorderFactory.createEmptyBorder());
        formScroll.setOpaque(false);
        formScroll.getViewport().setOpaque(false);
        formScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        formScroll.getVerticalScrollBar().setUnitIncrement(12);
        form.add(formScroll, BorderLayout.CENTER);

        JPanel tp = panelPutih();
        tp.setLayout(new BorderLayout(0, 14));
        tp.setBorder(new EmptyBorder(20, 20, 18, 20));
        JLabel tt = new JLabel("Daftar Tugas");
        tt.setFont(new Font("SansSerif", Font.BOLD, 16));
        tt.setForeground(NAVY);
        tp.add(tt, BorderLayout.NORTH);
        table.setDefaultEditor(Object.class, null);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setRowHeight(38);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(new Color(239, 242, 247));
        table.setSelectionBackground(new Color(232, 239, 255));
        table.setSelectionForeground(NAVY);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 11));
        table.getTableHeader().setForeground(MUTED);
        table.getTableHeader().setBackground(new Color(248, 249, 252));
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setDefaultRenderer(this);
        int[] widths = { 40, 115, 185, 105, 85 };
        for (int i = 0; i < widths.length; i++)
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        for (int i = 0; i < table.getColumnCount(); i++)
            table.getColumnModel().getColumn(i).setCellRenderer(this);
        JScrollPane sc = new JScrollPane(table);
        sc.setBorder(BorderFactory.createLineBorder(BORDER));
        sc.getViewport().setBackground(Color.WHITE);
        tp.add(sc, BorderLayout.CENTER);
        JLabel hint = new JLabel("Pilih salah satu tugas pada tabel untuk mengubah atau menghapusnya.");
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        hint.setForeground(MUTED);
        tp.add(hint, BorderLayout.SOUTH);
        JPanel konten = new JPanel(new BorderLayout(16, 0));
        konten.setOpaque(false);
        form.setPreferredSize(new Dimension(280, 0));
        konten.add(form, BorderLayout.WEST);
        konten.add(tp, BorderLayout.CENTER);
        JPanel tengah = new JPanel(new BorderLayout(0, 16));
        tengah.setOpaque(false);
        tengah.add(atas, BorderLayout.NORTH);
        tengah.add(konten, BorderLayout.CENTER);
        halaman.add(tengah, BorderLayout.CENTER);
        add(halaman, BorderLayout.CENTER);
    }

    public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
        if (r == -1) {
            JLabel l = (JLabel) headerRend.getTableCellRendererComponent(t, v, s, f, r, c);
            l.setFont(new Font("SansSerif", Font.BOLD, 11));
            l.setForeground(MUTED);
            l.setBackground(new Color(248, 249, 252));
            l.setOpaque(true);
            l.setHorizontalAlignment(SwingConstants.CENTER);
            l.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, c < t.getColumnCount() - 1 ? 1 : 0, BORDER),
                    new EmptyBorder(0, 8, 0, 8)));
            return l;
        }
        Component x = cellRend.getTableCellRendererComponent(t, v, s, f, r, c);
        cellRend.setBorder(new EmptyBorder(0, 10, 0, 10));
        x.setFont(new Font("SansSerif", Font.PLAIN, 12));
        if (!s) {
            x.setBackground(Color.WHITE);
            x.setForeground(TEXT);
            if (c == 4) {
                String st = String.valueOf(v);
                if (st.equals("Selesai"))
                    x.setForeground(new Color(40, 145, 100));
                else if (st.equals("Proses"))
                    x.setForeground(new Color(55, 120, 190));
                else
                    x.setForeground(new Color(190, 130, 45));
            } else if (c == 3 && r < t.getRowCount()) {
                try {
                    LocalDate d = LocalDate.parse(String.valueOf(v), Tugas.FORMAT);
                    if (d.isBefore(LocalDate.now()) && !"Selesai".equals(t.getValueAt(r, 4)))
                        x.setForeground(new Color(190, 65, 65));
                } catch (Exception ignored) {
                }
            }
        }
        return x;
    }

    private JPanel panelPutih() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createLineBorder(BORDER));
        return p;
    }

    private JPanel kartu(String nama, JLabel angka, Color warna) {
        JPanel p = panelPutih();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(13, 16, 13, 16)));
        JLabel l = new JLabel(nama);
        l.setFont(new Font("SansSerif", 0, 12));
        l.setForeground(MUTED);
        angka.setFont(new Font("SansSerif", 1, 23));
        angka.setForeground(warna);
        p.add(l);
        p.add(Box.createVerticalStrut(5));
        p.add(angka);
        return p;
    }

    private void tambahField(JPanel p, String nama, JTextField f) {
        JLabel l = label(nama);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(l);
        p.add(Box.createVerticalStrut(5));
        f.setFont(new Font("SansSerif", 0, 13));
        f.setForeground(TEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(7, 10, 7, 10)));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        f.setPreferredSize(new Dimension(0, 34));
        f.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(f);
        p.add(Box.createVerticalStrut(10));
    }

    private JPanel barisTombol(JButton kiri, JButton kanan) {
        JPanel row = new JPanel(new GridLayout(1, 2, 10, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        row.add(kiri);
        row.add(kanan);
        return row;
    }

    private JLabel label(String s) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("SansSerif", 1, 12));
        l.setForeground(TEXT);
        return l;
    }

    private JButton tombol(String s, Color bg, Color fg) {
        JButton b = new JButton(s);
        b.setFont(new Font("SansSerif", 1, 12));
        b.setForeground(fg);
        b.setBackground(bg);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        b.setPreferredSize(new Dimension(115, 35));
        return b;
    }

    // Akses komponen untuk dipakai controller (TodoApp)
    public JTextField getTxtMk() {
        return txtMk;
    }

    public JTextField getTxtJudul() {
        return txtJudul;
    }

    public JTextField getTxtDeadline() {
        return txtDeadline;
    }

    public JComboBox<String> getCmbStatus() {
        return cmbStatus;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public JButton getBtnTambah() {
        return btnTambah;
    }

    public JButton getBtnUbah() {
        return btnUbah;
    }

    public JButton getBtnHapus() {
        return btnHapus;
    }

    public JButton getBtnBersih() {
        return btnBersih;
    }

    public JButton getBtnSimpan() {
        return btnSimpan;
    }

    public void perbaruiRingkasan(List<Tugas> data) {
        int b = 0, p = 0, s = 0;
        for (Tugas t : data) {
            if (t.getStatus().equals("Belum"))
                b++;
            else if (t.getStatus().equals("Proses"))
                p++;
            else if (t.getStatus().equals("Selesai"))
                s++;
        }
        lblTotal.setText("" + data.size());
        lblBelum.setText("" + b);
        lblProses.setText("" + p);
        lblSelesai.setText("" + s);
    }

    public void bersihkanForm() {
        txtMk.setText("");
        txtJudul.setText("");
        txtDeadline.setText("");
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
    }
}
