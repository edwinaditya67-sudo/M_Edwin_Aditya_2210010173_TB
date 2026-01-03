package krsapp;

import krsapp.ui.MainMenu;
import krsapp.ui.UIUtil;

import javax.swing.*;

public class App {
 public static void main(String[] args) {
 UIUtil.setSystemLookAndFeel();
 SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
 }
}
