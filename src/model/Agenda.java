package model;

public class Agenda {
    private String tanggal;
    private String kegiatan;
    private String catatan;

    public Agenda(String tanggal, String kegiatan, String catatan) {
        this.tanggal = tanggal;
        this.kegiatan = kegiatan;
        this.catatan = catatan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getKegiatan() {
        return kegiatan;
    }

    public void setKegiatan(String kegiatan) {
        this.kegiatan = kegiatan;
    }

    public String getCatatan() {
        return catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }
}
