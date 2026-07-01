package model;

public class PasienModel {

    private int id;
    private String noAntrian;
    private String namaPemilik;
    private String namaHewan;
    private int usia;
    private String spesies;
    private String keluhan;

    // Constructor Kosong
    public PasienModel() {
    }

    // Constructor Lengkap
    public PasienModel(int id, String noAntrian, String namaPemilik,
            String namaHewan, int usia, String spesies, String keluhan) {

        this.id = id;
        this.noAntrian = noAntrian;
        this.namaPemilik = namaPemilik;
        this.namaHewan = namaHewan;
        this.usia = usia;
        this.spesies = spesies;
        this.keluhan = keluhan;
    }

    // ===========================
    // Getter & Setter
    // ===========================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNoAntrian() {
        return noAntrian;
    }

    public void setNoAntrian(String noAntrian) {
        this.noAntrian = noAntrian;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public void setNamaPemilik(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }

    public String getNamaHewan() {
        return namaHewan;
    }

    public void setNamaHewan(String namaHewan) {
        this.namaHewan = namaHewan;
    }

    public int getUsia() {
        return usia;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public String getSpesies() {
        return spesies;
    }

    public void setSpesies(String spesies) {
        this.spesies = spesies;
    }

    public String getKeluhan() {
        return keluhan;
    }

    public void setKeluhan(String keluhan) {
        this.keluhan = keluhan;
    }

}