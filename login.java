import javax.swing.*;

public class Login {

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
        int intentos = 0;
        boolean acceso = false;

        while (intentos < 3 && !acceso) {
            String user = JOptionPane.showInputDialog("Ingrese usuario:");
            String pass = JOptionPane.showInputDialog("Ingrese contraseña:");

            // Validación campos vacíos
            if (user == null || pass == null) {
                JOptionPane.showMessageDialog(null, "❌ Operación cancelada.");
                break;
            }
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

