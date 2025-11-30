

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;


class SanPham {
    String maSP, tenSP;
    double giaBan;
    int soLuong;

    public SanPham(String maSP, String tenSP, double giaBan, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }
    public String toString() { return maSP + ";" + tenSP + ";" + giaBan + ";" + soLuong; }
}


public class UngDungQuanLyBanHang extends JFrame {

    ArrayList<SanPham> listSP = new ArrayList<>();
    DefaultTableModel modelKho, modelLichSu;
    JTable tableKho, tableLichSu;
    JTextField txtMa, txtTen, txtGia, txtSoLuong;
    
    final String FILE_KHO = "khohang.txt";
    final String FILE_LICHSU = "lichsuban.txt";
    
    
    final Color DARK_BG = new Color(45, 52, 54);        
    final Color DARK_PANEL = new Color(60, 60, 60);     
    final Color ACCENT_COLOR = new Color(0, 206, 201);  
    final Color TEXT_COLOR = new Color(223, 230, 233);  
    final Color RED_COLOR = new Color(255, 118, 117);   
    
    final Font FONT_MAIN = new Font("Consolas", Font.PLAIN, 14); 
    final Font FONT_BOLD = new Font("Consolas", Font.BOLD, 15);

    public UngDungQuanLyBanHang() {
        
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {}
        
        
        UIManager.put("control", DARK_BG);
        UIManager.put("text", TEXT_COLOR);
        UIManager.put("nimbusBase", DARK_BG);
        UIManager.put("nimbusFocus", ACCENT_COLOR);

        setTitle("SYSTEM MANAGER [DARK MODE]");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(DARK_BG); 

        
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(30, 30, 30));
        panelHeader.setBorder(new LineBorder(ACCENT_COLOR, 1)); 
        JLabel lblTitle = new JLabel("⚡ HỆ THỐNG QUẢN LÝ BÁN HÀNG v2.0");
        lblTitle.setForeground(ACCENT_COLOR);
        lblTitle.setFont(new Font("Consolas", Font.BOLD, 26));
        lblTitle.setBorder(new EmptyBorder(15, 0, 15, 0));
        panelHeader.add(lblTitle);
        add(panelHeader, BorderLayout.NORTH);

        
        JTabbedPane tabPane = new JTabbedPane();
        tabPane.setFont(FONT_BOLD);
        tabPane.setBackground(DARK_BG);
        tabPane.setForeground(Color.WHITE);

        
        JPanel panelKho = new JPanel(new BorderLayout(10, 10));
        panelKho.setBackground(DARK_BG);
        panelKho.setBorder(new EmptyBorder(10, 10, 10, 10));
        
       
        JPanel panelInput = new JPanel(new GridLayout(2, 4, 20, 15));
        panelInput.setBackground(DARK_PANEL);
        TitledBorder border = BorderFactory.createTitledBorder(new LineBorder(ACCENT_COLOR), " [ NHẬP DỮ LIỆU ] ");
        border.setTitleColor(ACCENT_COLOR);
        border.setTitleFont(FONT_BOLD);
        panelInput.setBorder(border);
        
        txtMa = createTextField();
        txtTen = createTextField();
        txtGia = createTextField();
        txtSoLuong = createTextField();

        panelInput.add(createLabel("Mã Sản Phẩm:")); panelInput.add(txtMa);
        panelInput.add(createLabel("Tên Sản Phẩm:")); panelInput.add(txtTen);
        panelInput.add(createLabel("Giá Bán:")); panelInput.add(txtGia);
        panelInput.add(createLabel("Số Lượng:")); panelInput.add(txtSoLuong);

        
        String[] headersKho = {"MÃ SP", "TÊN SẢN PHẨM", "GIÁ (VNĐ)", "TỒN KHO"};
        modelKho = new DefaultTableModel(headersKho, 0);
        tableKho = new JTable(modelKho);
        styleDarkTable(tableKho);
        
       
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBtn.setBackground(DARK_BG);
        JButton btnThem = createButton("THÊM MỚI", ACCENT_COLOR, Color.BLACK);
        JButton btnXoa = createButton("XÓA BỎ", RED_COLOR, Color.BLACK);
        JButton btnBan = createButton("THANH TOÁN", Color.WHITE, Color.BLACK);
        JButton btnLuu = createButton("LƯU DATA", new Color(108, 92, 231), Color.WHITE); 

        panelBtn.add(btnThem);
        panelBtn.add(btnXoa);
        panelBtn.add(btnBan);
        panelBtn.add(btnLuu);

        panelKho.add(panelInput, BorderLayout.NORTH);
        panelKho.add(new JScrollPane(tableKho), BorderLayout.CENTER);
        panelKho.add(panelBtn, BorderLayout.SOUTH);

        
        JPanel panelLichSu = new JPanel(new BorderLayout());
        panelLichSu.setBackground(DARK_BG);
        String[] headersLS = {"THỜI GIAN", "TÊN SẢN PHẨM", "SỐ LƯỢNG", "TỔNG TIỀN"};
        modelLichSu = new DefaultTableModel(headersLS, 0);
        tableLichSu = new JTable(modelLichSu);
        styleDarkTable(tableLichSu);
        
        panelLichSu.add(new JScrollPane(tableLichSu), BorderLayout.CENTER);

        tabPane.addTab("QUẢN LÝ KHO", null, panelKho, "Quản lý tồn kho");
        tabPane.addTab("LỊCH SỬ GIAO DỊCH", null, panelLichSu, "Lịch sử bán hàng");
        add(tabPane, BorderLayout.CENTER);

        
        btnThem.addActionListener(e -> {
            try {
                String ma = txtMa.getText();
                String ten = txtTen.getText();
                if(ma.isEmpty() || ten.isEmpty()) return;
                double gia = Double.parseDouble(txtGia.getText());
                int sl = Integer.parseInt(txtSoLuong.getText());
                SanPham sp = new SanPham(ma, ten, gia, sl);
                listSP.add(sp);
                modelKho.addRow(new Object[]{ma, ten, String.format("%,.0f", gia), sl});
                clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Lỗi nhập số!"); }
        });

        btnXoa.addActionListener(e -> {
            int r = tableKho.getSelectedRow();
            if(r>=0) { listSP.remove(r); modelKho.removeRow(r); }
        });

        btnBan.addActionListener(e -> {
            int row = tableKho.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Chưa chọn sản phẩm!"); return; }
            String input = JOptionPane.showInputDialog(this, "Nhập số lượng bán:");
            if (input != null) {
                try {
                    int slMua = Integer.parseInt(input);
                    SanPham sp = listSP.get(row);
                    if (slMua <= sp.soLuong) {
                        sp.soLuong -= slMua;
                        refreshTable();
                        double tien = slMua * sp.giaBan;
                        String time = new SimpleDateFormat("dd/MM HH:mm").format(new Date());
                        modelLichSu.addRow(new Object[]{time, sp.tenSP, slMua, String.format("%,.0f", tien)});
                        ghiFileLichSu(time + ";" + sp.tenSP + ";" + slMua + ";" + tien);
                    } else JOptionPane.showMessageDialog(this, "Không đủ hàng!");
                } catch (Exception ex) {}
            }
        });

        btnLuu.addActionListener(e -> ghiFileKho());

        docFileKho();
        docFileLichSu();
    }

    
    
    JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_MAIN);
        lbl.setForeground(TEXT_COLOR);
        return lbl;
    }

    JTextField createTextField() {
        JTextField txt = new JTextField();
        txt.setFont(FONT_MAIN);
        txt.setBackground(new Color(80, 80, 80));
        txt.setForeground(Color.WHITE); 
        txt.setCaretColor(ACCENT_COLOR); 
        txt.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.GRAY), 
            new EmptyBorder(5, 5, 5, 5)));
        return txt;
    }

    JButton createButton(String text, Color bg, Color textCol) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BOLD);
        btn.setBackground(bg);
        btn.setForeground(textCol);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        return btn;
    }

    void styleDarkTable(JTable table) {
        table.setFont(FONT_MAIN);
        table.setRowHeight(35);
        table.setBackground(DARK_PANEL);
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(100, 100, 100));
        table.setSelectionBackground(ACCENT_COLOR);
        table.setSelectionForeground(Color.BLACK);
        
       
        table.getTableHeader().setFont(FONT_BOLD);
        table.getTableHeader().setBackground(new Color(30, 30, 30));
        table.getTableHeader().setForeground(ACCENT_COLOR);
        ((DefaultTableCellRenderer)table.getTableHeader().getDefaultRenderer())
            .setHorizontalAlignment(JLabel.CENTER);
    }
    
    void refreshTable() {
        modelKho.setRowCount(0);
        for(SanPham sp : listSP) modelKho.addRow(new Object[]{sp.maSP, sp.tenSP, String.format("%,.0f", sp.giaBan), sp.soLuong});
    }

    
    void clearForm() { txtMa.setText(""); txtTen.setText(""); txtGia.setText(""); txtSoLuong.setText(""); }
    void ghiFileKho() { 
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_KHO))){ 
            for(SanPham sp : listSP) { bw.write(sp.toString()); bw.newLine(); }
            JOptionPane.showMessageDialog(this, "Data Saved!");
        } catch(Exception e){}
    }
    void docFileKho() {
        File f = new File(FILE_KHO); if(!f.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            String l; while((l=br.readLine())!=null) {
                String[] p = l.split(";"); if(p.length==4) listSP.add(new SanPham(p[0],p[1],Double.parseDouble(p[2]),Integer.parseInt(p[3])));
            } refreshTable();
        } catch(Exception e){}
    }
    void ghiFileLichSu(String d) { try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_LICHSU,true))){ bw.write(d); bw.newLine(); }catch(Exception e){} }
    void docFileLichSu() {
        File f = new File(FILE_LICHSU); if(!f.exists()) return;
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            String l; while((l=br.readLine())!=null) {
                String[] p = l.split(";"); if(p.length==4) modelLichSu.addRow(new Object[]{p[0],p[1],p[2],String.format("%,.0f",Double.parseDouble(p[3]))});
            }
        } catch(Exception e){}
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UngDungQuanLyBanHang().setVisible(true));
    }
}