package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Koneksi;

public class PasienController {

    private Koneksi koneksi = new Koneksi();

    //==============================
    // TAMBAH ANTRIAN
    //==============================
    public void tambahPasien(String namaPemilik,
                             String namaHewan,
                             int usia,
                             String spesies,
                             String keluhan) {

        String sql = "INSERT INTO pasien "
                + "(no_antrian,nama_pemilik,nama_hewan,usia,spesies,keluhan)"
                + " VALUES (?,?,?,?,?,?)";

        try(Connection conn = koneksi.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql)){

            pst.setString(1, generateNoAntrian());
            pst.setString(2, namaPemilik);
            pst.setString(3, namaHewan);
            pst.setInt(4, usia);
            pst.setString(5, spesies);
            pst.setString(6, keluhan);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Antrian berhasil ditambahkan.");

        }catch(SQLException e){

            JOptionPane.showMessageDialog(null,
                    "Gagal menambah data\n"+e.getMessage());

        }

    }

    //==============================
    // LOAD TABEL
    //==============================
    public void loadTabel(DefaultTableModel model){

        model.setRowCount(0);

        String sql="SELECT * FROM pasien ORDER BY id ASC";

        try(Connection conn=koneksi.getConnection();
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            while(rs.next()){

                model.addRow(new Object[]{

                    rs.getString("no_antrian"),
                    rs.getString("nama_pemilik"),
                    rs.getString("nama_hewan"),
                    rs.getInt("usia"),
                    rs.getString("spesies"),
                    rs.getString("keluhan")

                });

            }

        }catch(SQLException e){

            JOptionPane.showMessageDialog(null,e.getMessage());

        }

    }

    //==============================
    // PANGGIL ANTRIAN
    //==============================
    public String[] panggilPasien(){

        String sql="SELECT * FROM pasien ORDER BY id ASC LIMIT 1";

        try(Connection conn=koneksi.getConnection();
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            if(rs.next()){

                return new String[]{

                    rs.getString("no_antrian"),
                    rs.getString("nama_pemilik"),
                    rs.getString("nama_hewan")

                };

            }

        }catch(SQLException e){

            JOptionPane.showMessageDialog(null,e.getMessage());

        }

        return null;

    }

    //==============================
    // SELESAI PERIKSA
    //==============================
    public void selesaiPeriksa(){

        String sql="DELETE FROM pasien ORDER BY id ASC LIMIT 1";

        try(Connection conn=koneksi.getConnection();
            PreparedStatement pst=conn.prepareStatement(sql)){

            pst.executeUpdate();

        }catch(SQLException e){

            JOptionPane.showMessageDialog(null,e.getMessage());

        }

    }

    //==============================
    // HAPUS ANTRIAN
    //==============================
    public void hapusAntrian(String noAntrian){

        String sql="DELETE FROM pasien WHERE no_antrian=?";

        try(Connection conn=koneksi.getConnection();
            PreparedStatement pst=conn.prepareStatement(sql)){

            pst.setString(1,noAntrian);

            pst.executeUpdate();

        }catch(SQLException e){

            JOptionPane.showMessageDialog(null,e.getMessage());

        }

    }

    //==============================
    // NOMOR ANTRIAN OTOMATIS
    //==============================
    private String generateNoAntrian(){

        String nomor="A001";

        String sql="SELECT MAX(id) as id FROM pasien";

        try(Connection conn=koneksi.getConnection();
            Statement st=conn.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            if(rs.next()){

                int id=rs.getInt("id")+1;

                nomor=String.format("A%03d",id);

            }

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

        return nomor;

    }

}