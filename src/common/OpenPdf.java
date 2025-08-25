/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package common;

import dao.InventoryUtils;
import java.io.File;
import javax.swing.JOptionPane;

/**
 *
 * @author Nam
 */
public class OpenPdf {

    public static void OpenById(String id) {
        try {
            // Tạo đường dẫn đến file PDF
            File file = new File(InventoryUtils.billPath + id + ".pdf");

            // Kiểm tra nếu file tồn tại
            if (file.exists()) {
                Process p = Runtime
                        .getRuntime()
                        .exec("rundll32 url.dll,FileProtocolHandler \"" + file.getAbsolutePath() + "\"");
            } else {
                // Thông báo nếu file không tồn tại
                JOptionPane.showMessageDialog(null, "File does not exist");
            }
        } catch (Exception e) {
            // Thông báo lỗi nếu xảy ra ngoại lệ
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

}
