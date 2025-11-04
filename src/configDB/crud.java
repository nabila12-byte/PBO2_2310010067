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
    private String namaDB = "masjid_db"; // Nama database sesuai file SQL
    private String url = "jdbc:mysql://localhost:3306/" + namaDB + "?useSSL=false&serverTimezone=UTC";
    private String username = "root";
    private String password = "";
    private Connection koneksi;
    
    // Variabel yang akan digunakan untuk menampung data hasil SELECT (jika diperlukan)
    public String VAR_NAMA = null; 
    
    public crud() {
        try {
            // Memuat driver MySQL, pastikan driver ada di Libraries
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            koneksi = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil dikoneksikan ke database " + namaDB);
        } catch (SQLException error) {
            // Tampilkan pesan kesalahan jika koneksi gagal
            JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + error.getMessage());
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver JDBC tidak ditemukan: " + e.getMessage());
        }
    }

    // Method Simpan/Tambah Jamaah (CREATE)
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

    // Method Ubah Jamaah (UPDATE) - Menggunakan id_jamaah sebagai kriteria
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
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal mengubah data Jamaah: " + e.getMessage());
        }
        return false;
    }

    // Method Hapus Jamaah (DELETE)
    public boolean hapusJamaah(int id_jamaah) {
        String sql = "DELETE FROM jamaah WHERE id_jamaah = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_jamaah);
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Data Jamaah berhasil dihapus!");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus data Jamaah: " + e.getMessage());
        }
        return false;
    }
    // --- CRUD untuk tabel 'donatur' ---

    // Method Simpan/Tambah Donatur (CREATE)
    public boolean simpanDonatur(String nama, String jenis_donasi, double jumlah, String tanggal) {
        String sql = "INSERT INTO donatur(nama, jenis_donasi, jumlah, tanggal) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama);
            perintah.setString(2, jenis_donasi); // Nilai harus 'zakat', 'infaq', atau 'sodaqoh'
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal); // Format tanggal harus 'YYYY-MM-DD'
            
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
    // Method Ubah Donatur (UPDATE) - Menggunakan id_donatur sebagai kriteria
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
    // Method Hapus Donatur (DELETE)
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
    // Method Ubah Keuangan (UPDATE)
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
    // Method Hapus Keuangan (DELETE)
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
    // --- CRUD untuk tabel 'keuangan' ---

    // Method Simpan/Tambah Keuangan (CREATE)
    public boolean simpanKeuangan(String jenis_transaksi, String keterangan, double jumlah, String tanggal) {
        String sql = "INSERT INTO keuangan(jenis_transaksi, keterangan, jumlah, tanggal) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, jenis_transaksi); // Nilai harus 'pemasukkan' atau 'pengeluaran'
            perintah.setString(2, keterangan);
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal); // Format tanggal harus 'YYYY-MM-DD'
            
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
    // --- CRUD untuk tabel 'zakat' ---

    // Method Simpan/Tambah Zakat (CREATE)
    public boolean simpanZakat(String nama_muzakki, String jenis_zakat, double jumlah, String tanggal) {
        String sql = "INSERT INTO zakat(nama_muzakki, jenis_zakat, jumlah, tanggal) VALUES(?, ?, ?, ?)";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setString(1, nama_muzakki);
            perintah.setString(2, jenis_zakat); // Nilai harus 'penghasilan', 'fitrah', atau 'maal'
            perintah.setDouble(3, jumlah);
            perintah.setString(4, tanggal); // Format tanggal harus 'YYYY-MM-DD'
            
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
    // Method Ubah Zakat (UPDATE)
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
    // Method Hapus Zakat (DELETE)
    public boolean hapusZakat(int id_zakat) {
        String sql = "DELETE FROM zakat WHERE id_zakat = ?";
        try (PreparedStatement perintah = koneksi.prepareStatement(sql)) {
            perintah.setInt(1, id_zakat);
            
            int rowsDeleted = perintah.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Data Zakat berhasil dihapus!");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Data Zakat dengan ID " + id_zakat + " tidak ditemukan.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal menghapus Data Zakat: " + e.getMessage());
        }
        return false;
    }
    // --- CRUD untuk tabel 'jadwal_kegiatan' ---

    // Method Simpan/Tambah Jadwal Kegiatan (CREATE)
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

    // Method Ubah Jadwal Kegiatan (UPDATE)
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

    // Method Hapus Jadwal Kegiatan (DELETE)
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
    
}
