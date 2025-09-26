import javax.swing.*;
import java.awt.*;

public class login {

    // Datos predefinidos
    private static final String USUARIO = "admin";
    private static final String PASSWORD = "1234";

    // Método para validar credenciales
    public static boolean validar(String user, String pass) {
        if (user == null || pass == null) {
            return false; // Si el usuario presiona "Cancelar"
        }
        return USUARIO.equalsIgnoreCase(user.trim()) && PASSWORD.equals(pass.trim());
    }

    // Método principal con JOptionPane
    public static void main(String[] args) {
        // 🎨 Personalización global del JOptionPane
        UIManager.put("OptionPane.background", new Color(240, 248, 255)); // Azul claro
        UIManager.put("Panel.background", new Color(240, 248, 255));
        UIManager.put("OptionPane.messageFont", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("OptionPane.buttonFont", new Font("Segoe UI", Font.BOLD, 13));
        UIManager.put("Button.background", new Color(100, 149, 237)); // Azul cornflower
        UIManager.put("Button.foreground", Color.white);

        int intentos = 0;
        boolean acceso = false;

        // Icono personalizado
        Icon iconoLogin = UIManager.getIcon("OptionPane.informationIcon");

        while (intentos < 3 && !acceso) {
            JTextField userField = new JTextField();
            JPasswordField passField = new JPasswordField();

            Object[] message = {
                "👤 Usuario:", userField,
                "🔑 Contraseña:", passField
            };

            int option = JOptionPane.showOptionDialog(
                    null,
                    message,
                    "🔐 Login de Acceso",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    iconoLogin,
                    new Object[]{"Ingresar", "Cancelar"},
                    "Ingresar"
            );

            if (option != JOptionPane.OK_OPTION) {
                JOptionPane.showMessageDialog(null, "❌ Operación cancelada.");
                break;
            }

            String user = userField.getText();
            String pass = new String(passField.getPassword());

            // Validación campos vacíos
            if (user.trim().isEmpty() || pass.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "⚠️ Usuario y contraseña no pueden estar vacíos.");
                intentos++;
                continue;
            }

            // Validación credenciales
            if (validar(user, pass)) {
                JOptionPane.showMessageDialog(null, "✅ Bienvenido " + user.trim() + "!");
                acceso = true;
            } else {
                JOptionPane.showMessageDialog(null, "❌ Usuario o contraseña incorrectos.\nIntento " + (intentos + 1) + " de 3.");
                intentos++;
            }
        }

        if (!acceso && intentos >= 3) {
            JOptionPane.showMessageDialog(null, "⛔ Demasiados intentos fallidos. Acceso bloqueado.");
        }
    }
}
