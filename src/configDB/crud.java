/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configDB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author LENOVO
 */
public class crud {
    private String namaDB = "masjid_db"; 
    private String url = "jdbc:mysql://localhost:3306/" + namaDB + "?useSSL=false&serverTimezone=UTC";
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    
    // Variabel yang akan digunakan untuk menampung data hasil SELECT (jika diperlukan)
    public String VAR_NAMA = null; 
    
    public crud() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database " + namaDB);
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + error.getMessage());
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver JDBC tidak ditemukan: " + e.getMessage());
        }
    }

    // =================================================================
    // A. CRUD & SEARCH: 'jamaah'
    // =================================================================

    public boolean simpanJamaah(String nama, String alamat, String no_hp) {
        String sql = "INSERT INTO jamaah(nama, alamat, no_hp) VALUES(?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama);
            perintah.setString(2, alamat);
            perintah.setString(3, no_hp);
            int rowsInserted = perintah.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Data Jamaah berhasil disimpan!");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data Jamaah: " + e.getMessage());
        }
        return false;
    }

    public boolean ubahJamaah(int id_jamaah, String nama, String alamat, String no_hp) {
        String sql = "UPDATE jamaah SET nama = ?, alamat = ?, no_hp = ? WHERE id_jamaah = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama);
            perintah.setString(2, alamat);
            perintah.setString(3, no_hp);
            perintah.setInt(4, id_jamaah);
            int rowsUpdated = perintah.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Data Jamaah berhasil diubah!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Jamaah dengan ID " + id_jamaah + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data Jamaah: " + e.getMessage());
        }
        return false;
    }

    public boolean hapusJamaah(int id_jamaah) {
        String sql = "DELETE FROM jamaah WHERE id_jamaah = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_jamaah);
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Data Jamaah berhasil dihapus!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Jamaah dengan ID " + id_jamaah + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data Jamaah: " + e.getMessage());
        }
        return false;
    }
    
    public ResultSet tampilDataJamaah() {
        try {
            String sql = "SELECT * FROM jamaah"; 
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error tampil data Jamaah: " + e.getMessage());
            return null;
        }
    }
    
    public ResultSet cariDataJamaah(String keyword) {
        try {
            String sql = "SELECT * FROM jamaah WHERE nama LIKE '%" + keyword + "%' OR alamat LIKE '%" + keyword + "%' OR no_hp LIKE '%" + keyword + "%'";
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error pencarian data Jamaah: " + e.getMessage());
            return null;
        }
    }


    // =================================================================
    // B. CRUD & SEARCH: 'donatur'
    // =================================================================

    public boolean simpanDonatur(String nama, String jenis_donasi, double jumlah, String tanggal) {
        String sql = "INSERT INTO donatur(nama, jenis_donasi, jumlah, tanggal) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama);
            perintah.setString(2, jenis_donasi); 
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal); 
            int rowsInserted = perintah.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Data Donatur berhasil disimpan!");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan data Donatur: " + e.getMessage());
        }
        return false;
    }
    
    public boolean ubahDonatur(int id_donatur, String nama, String jenis_donasi, double jumlah, String tanggal) {
        String sql = "UPDATE donatur SET nama = ?, jenis_donasi = ?, jumlah = ?, tanggal = ? WHERE id_donatur = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama);
            perintah.setString(2, jenis_donasi);
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal);
            perintah.setInt(5, id_donatur);
            int rowsUpdated = perintah.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Data Donatur berhasil diubah!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Donatur dengan ID " + id_donatur + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data Donatur: " + e.getMessage());
        }
        return false;
    }
    
    public boolean hapusDonatur(int id_donatur) {
        String sql = "DELETE FROM donatur WHERE id_donatur = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_donatur);
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Data Donatur berhasil dihapus!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Donatur dengan ID " + id_donatur + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data Donatur: " + e.getMessage());
        }
        return false;
    }
    
    public ResultSet tampilDataDonatur() {
        try {
            String sql = "SELECT * FROM donatur"; 
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error tampil data Donatur: " + e.getMessage());
            return null;
        }
    }
    
    public ResultSet cariDataDonatur(String keyword) {
        try {
            String sql = "SELECT * FROM donatur WHERE nama LIKE '%" + keyword + "%' OR jenis_donasi LIKE '%" + keyword + "%'";
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error pencarian data Donatur: " + e.getMessage());
            return null;
        }
    }


    // =================================================================
    // C. CRUD & SEARCH: 'jadwal_kegiatan'
    // =================================================================

    public boolean simpanJadwalKegiatan(String nama_kegiatan, String tanggal, String waktu, String penanggung_jawab) {
        String sql = "INSERT INTO jadwal_kegiatan(nama_kegiatan, tanggal, waktu, penanggung_jawab) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama_kegiatan);
            perintah.setString(2, tanggal); 
            perintah.setString(3, waktu);   
            perintah.setString(4, penanggung_jawab);
            int rowsInserted = perintah.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Jadwal Kegiatan berhasil disimpan!");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan Jadwal Kegiatan: " + e.getMessage());
        }
        return false;
    }

    public boolean ubahJadwalKegiatan(int id_kegiatan, String nama_kegiatan, String tanggal, String waktu, String penanggung_jawab) {
        String sql = "UPDATE jadwal_kegiatan SET nama_kegiatan = ?, tanggal = ?, waktu = ?, penanggung_jawab = ? WHERE id_kegiatan = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama_kegiatan);
            perintah.setString(2, tanggal);
            perintah.setString(3, waktu);
            perintah.setString(4, penanggung_jawab);
            perintah.setInt(5, id_kegiatan);
            int rowsUpdated = perintah.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Jadwal Kegiatan berhasil diubah!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Jadwal Kegiatan dengan ID " + id_kegiatan + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah Jadwal Kegiatan: " + e.getMessage());
        }
        return false;
    }

    public boolean hapusJadwalKegiatan(int id_kegiatan) {
        String sql = "DELETE FROM jadwal_kegiatan WHERE id_kegiatan = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_kegiatan);
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Jadwal Kegiatan berhasil dihapus!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Jadwal Kegiatan dengan ID " + id_kegiatan + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus Jadwal Kegiatan: " + e.getMessage());
        }
        return false;
    }
    
    public ResultSet tampilDataJadwalKegiatan() {
        try {
            String sql = "SELECT * FROM jadwal_kegiatan"; 
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error tampil data Jadwal Kegiatan: " + e.getMessage());
            return null;
        }
    }
    
    public ResultSet cariDataJadwalKegiatan(String keyword) {
        try {
            String sql = "SELECT * FROM jadwal_kegiatan WHERE nama_kegiatan LIKE '%" + keyword + "%' OR penanggung_jawab LIKE '%" + keyword + "%'";
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error pencarian data Jadwal Kegiatan: " + e.getMessage());
            return null;
        }
    }


    // =================================================================
    // D. CRUD & SEARCH: 'keuangan'
    // =================================================================

    public boolean simpanKeuangan(String jenis_transaksi, String keterangan, double jumlah, String tanggal) {
        String sql = "INSERT INTO keuangan(jenis_transaksi, keterangan, jumlah, tanggal) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, jenis_transaksi); 
            perintah.setString(2, keterangan);
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal); 
            int rowsInserted = perintah.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Data Keuangan berhasil disimpan!");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan Data Keuangan: " + e.getMessage());
        }
        return false;
    }

    public boolean ubahKeuangan(int id_keuangan, String jenis_transaksi, String keterangan, double jumlah, String tanggal) {
        String sql = "UPDATE keuangan SET jenis_transaksi = ?, keterangan = ?, jumlah = ?, tanggal = ? WHERE id_keuangan = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, jenis_transaksi);
            perintah.setString(2, keterangan);
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal);
            perintah.setInt(5, id_keuangan);
            int rowsUpdated = perintah.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Data Keuangan berhasil diubah!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Keuangan dengan ID " + id_keuangan + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah Data Keuangan: " + e.getMessage());
        }
        return false;
    }

    public boolean hapusKeuangan(int id_keuangan) {
        String sql = "DELETE FROM keuangan WHERE id_keuangan = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_keuangan);
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Data Keuangan berhasil dihapus!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Keuangan dengan ID " + id_keuangan + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus Data Keuangan: " + e.getMessage());
        }
        return false;
    }
    
    public ResultSet tampilDataKeuangan() {
        try {
            String sql = "SELECT * FROM keuangan"; 
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error tampil data Keuangan: " + e.getMessage());
            return null;
        }
    }
    
    public ResultSet cariDataKeuangan(String keyword) {
        try {
            String sql = "SELECT * FROM keuangan WHERE keterangan LIKE '%" + keyword + "%' OR jenis_transaksi LIKE '%" + keyword + "%'";
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error pencarian data Keuangan: " + e.getMessage());
            return null;
        }
    }
    
    public double hitungTotal(String jenisTransaksi) {
        String sql = "SELECT SUM(jumlah) AS total FROM keuangan WHERE jenis_transaksi = ?";
        double total = 0.0;
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, jenisTransaksi);
            ResultSet res = perintah.executeQuery();
            if (res.next()) {
                total = res.getDouble("total");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error menghitung total " + jenisTransaksi + ": " + e.getMessage());
        }
        return total;
    }


    // =================================================================
    // E. CRUD & SEARCH: 'zakat' (Termasuk Hapus untuk Simulasi Distribusi)
    // =================================================================

    public boolean simpanZakat(String nama_muzakki, String jenis_zakat, double jumlah, String tanggal) {
        String sql = "INSERT INTO zakat(nama_muzakki, jenis_zakat, jumlah, tanggal) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama_muzakki);
            perintah.setString(2, jenis_zakat);
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal); 
            int rowsInserted = perintah.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Data Zakat berhasil disimpan!");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menyimpan Data Zakat: " + e.getMessage());
        }
        return false;
    }
    
    public boolean ubahZakat(int id_zakat, String nama_muzakki, String jenis_zakat, double jumlah, String tanggal) {
        String sql = "UPDATE zakat SET nama_muzakki = ?, jenis_zakat = ?, jumlah = ?, tanggal = ? WHERE id_zakat = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama_muzakki);
            perintah.setString(2, jenis_zakat);
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal);
            perintah.setInt(5, id_zakat);
            int rowsUpdated = perintah.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Data Zakat berhasil diubah!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Zakat dengan ID " + id_zakat + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah Data Zakat: " + e.getMessage());
        }
        return false;
    }

    public boolean hapusZakat(int id_zakat) {
        String sql = "DELETE FROM zakat WHERE id_zakat = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_zakat);
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                // Return true, pesan sukses akan ditangani di frame Distribusi
                return true; 
            } else {
                JOptionPane.showMessageDialog(null, "Zakat ID tidak ditemukan atau sudah disalurkan.");
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus Zakat (Simulasi Penyaluran): " + e.getMessage());
            return false;
        }
    }

    public ResultSet tampilDataZakat() {
        try {
            String sql = "SELECT * FROM zakat"; 
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error tampil data Zakat: " + e.getMessage());
            return null;
        }
    }

    public ResultSet cariDataZakat(String keyword) {
        try {
            String sql = "SELECT * FROM zakat WHERE nama_muzakki LIKE '%" + keyword + "%' OR jenis_zakat LIKE '%" + keyword + "%'";
            Statement perintah = koneksi.createStatement();
            ResultSet data = perintah.executeQuery(sql);
            return data;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error pencarian data Zakat: " + e.getMessage());
            return null;
        }
    }
}
