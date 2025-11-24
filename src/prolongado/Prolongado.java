/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prolongado;
import javax.swing.*;
import prolongado.ui.MainUI;

/**
 *
 * @author oicaniram
 */
public class Prolongado {

    public static void main(String[] args) {
        // Para deixar a aparência moderna no estilo sistema
        // no linux está um pouco bugado as cores do tema
        // qualquer problema é só comentar
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        Supermercado supermercado = Storage.loadOrCreate();

        SwingUtilities.invokeLater(() -> {
            MainUI app = new MainUI(supermercado);
            app.setVisible(true);
        });
    }
    
}
