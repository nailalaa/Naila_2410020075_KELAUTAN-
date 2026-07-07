package pkg2410020075_kelautan;

public class DataKelautan {
    private String salinitas;
    private String pasangSurut;
    private String keasaman;
    private String kuatOmbak;
    private String ketinggianAir;

    // Constructor (Untuk membuat objek baru)
    public DataKelautan(String salinitas, String pasangSurut, String keasaman, String kuatOmbak, String ketinggianAir) {
        this.salinitas = salinitas;
        this.pasangSurut = pasangSurut;
        this.keasaman = keasaman;
        this.kuatOmbak = kuatOmbak;
        this.ketinggianAir = ketinggianAir;
    }

    // Getter (Fungsi yang dicari oleh frameDataKelautan agar tidak error)
    public String getSalinitas() { return salinitas; }
    public String getPasangSurut() { return pasangSurut; }
    public String getKeasaman() { return keasaman; }
    public String getKuatOmbak() { return kuatOmbak; }
    public String getKetinggianAir() { return ketinggianAir; }
}