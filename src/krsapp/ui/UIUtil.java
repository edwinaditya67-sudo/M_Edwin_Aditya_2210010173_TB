package krsapp.ui;

import javax.swing.*;
import java.awt.*;

public class UIUtil {
 private UIUtil() {}

 public static void setSystemLookAndFeel() {
 try {
 UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
 } catch (Exception ignored) {}
 }

 public static void centerWindow(Window w) {
 Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
 int x = (d.width - w.getWidth()) / 2;
 int y = (d.height - w.getHeight()) / 2;
 w.setLocation(Math.max(0, x), Math.max(0, y));
 }

 public static void error(Component parent, String msg, Exception e) {
 JOptionPane.showMessageDialog(parent, msg + "\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
 }

 public static void info(Component parent, String msg) {
 JOptionPane.showMessageDialog(parent, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
 }

 public static boolean confirm(Component parent, String msg) {
 return JOptionPane.showConfirmDialog(parent, msg, "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
 }
}
