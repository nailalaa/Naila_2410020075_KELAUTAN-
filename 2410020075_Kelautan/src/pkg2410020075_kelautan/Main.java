package pkg2410020075_kelautan;

// Mengambil/import halaman frameLogin dari package UI
import UI.frameLogin;

public class Main {
    public static void main(String[] args) {
        // 1. Membuat objek baru dari frameLogin
        frameLogin login = new frameLogin();
        
        // 2. Mengatur agar frame muncul tepat di tengah layar
        login.setLocationRelativeTo(null);
        
        // 3. Perintah wajib agar framenya tampil/muncul saat di-run
        login.setVisible(true);
    }
}