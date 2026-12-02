import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

// Controller: mengatur proses aplikasi dan menghubungkan UI dengan data.
public class TodoApp {
    private final TodoUI ui;
    private final List<Tugas> data = new ArrayList<>();
    private final File file = new File("data/tugas.csv");

    public TodoApp() {
        ui = new TodoUI();
        pasangAksi();
        muatData();
        tampilkanData();
        ui.setVisible(true);
    }
    private void pasangAksi() {
        ui.getBtnTambah().addActionListener(e -> tambah());
        ui.getBtnUbah().addActionListener(e -> ubah());
        ui.getBtnHapus().addActionListener(e -> hapus());
        ui.getBtnBersih().addActionListener(e -> ui.bersihkanForm());
        ui.getBtnSimpan().addActionListener(e -> {
            if (simpanData()) pesan("Data berhasil disimpan ke " + file.getPath(), "Simpan CSV", JOptionPane.INFORMATION_MESSAGE);
        });
        ui.getTable().getSelectionModel().addListSelectionListener(e -> { if(!e.getValueIsAdjusting()) isiForm(); });
    }
    private void tambah() {
        try { Tugas t=bacaForm(); t.setId(idBerikutnya()); data.add(t); tampilkanData(); simpanData(); ui.bersihkanForm(); }
        catch(ValidationException e){ pesan(e.getMessage(),"Data belum valid",JOptionPane.WARNING_MESSAGE); }
    }
    private void ubah() {
        int baris=ui.getTable().getSelectedRow(); if(baris==-1){pesan("Pilih tugas terlebih dahulu.","Informasi",JOptionPane.INFORMATION_MESSAGE);return;}
        try { Tugas baru=bacaForm(); Tugas lama=data.get(ui.getTable().convertRowIndexToModel(baris));
            lama.setMataKuliah(baru.getMataKuliah()); lama.setJudul(baru.getJudul()); lama.setDeadline(baru.getDeadline()); lama.setStatus(baru.getStatus());
            tampilkanData();simpanData();ui.bersihkanForm();
        } catch(ValidationException e){pesan(e.getMessage(),"Data belum valid",JOptionPane.WARNING_MESSAGE);}
    }
    private void hapus() {
        int baris=ui.getTable().getSelectedRow(); if(baris==-1){pesan("Pilih tugas terlebih dahulu.","Informasi",JOptionPane.INFORMATION_MESSAGE);return;}
        int pilih=JOptionPane.showConfirmDialog(ui,"Yakin ingin menghapus tugas ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
        if(pilih==JOptionPane.YES_OPTION){data.remove(ui.getTable().convertRowIndexToModel(baris));tampilkanData();simpanData();ui.bersihkanForm();}
    }
    private Tugas bacaForm() throws ValidationException {
        String mk=ui.getTxtMk().getText().trim().toUpperCase(), judul=ui.getTxtJudul().getText().trim(), tanggal=ui.getTxtDeadline().getText().trim();
        if(mk.isEmpty()||judul.isEmpty()||tanggal.isEmpty())throw new ValidationException("Semua data harus diisi.");
        try{return new Tugas(0,mk,judul,LocalDate.parse(tanggal,Tugas.FORMAT),(String)ui.getCmbStatus().getSelectedItem());}
        catch(DateTimeParseException e){throw new ValidationException("Format tanggal salah. Gunakan dd-MM-yyyy.");}
    }
    private int idBerikutnya(){int id=1;for(Tugas t:data)if(t.getId()>=id)id=t.getId()+1;return id;}
    private void isiForm(){int baris=ui.getTable().getSelectedRow();if(baris!=-1){Tugas t=data.get(ui.getTable().convertRowIndexToModel(baris));ui.getTxtMk().setText(t.getMataKuliah());ui.getTxtJudul().setText(t.getJudul());ui.getTxtDeadline().setText(t.getDeadline().format(Tugas.FORMAT));ui.getCmbStatus().setSelectedItem(t.getStatus());}}
    private void tampilkanData(){ui.getModel().setRowCount(0);for(Tugas t:data)ui.getModel().addRow(t.toRow());ui.perbaruiRingkasan(data);}
    private void muatData(){try{data.addAll(CsvStorage.load(file));}catch(IOException e){pesan("Gagal membaca CSV: "+e.getMessage(),"Kesalahan",JOptionPane.ERROR_MESSAGE);}}
    private boolean simpanData(){try{CsvStorage.save(file,data);return true;}catch(IOException e){pesan("Gagal menyimpan CSV: "+e.getMessage(),"Kesalahan",JOptionPane.ERROR_MESSAGE);return false;}}
    private void pesan(String isi,String judul,int tipe){JOptionPane.showMessageDialog(ui,isi,judul,tipe);}
}
