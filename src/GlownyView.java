import javax.swing.*;
import java.awt.*;




public class GlownyView extends JFrame {

    private JTextField loginField;
    private JPasswordField hasloField;
    private JButton loginButton;
    private JLabel statusLabel;



    public GlownyView() {


        setTitle("System Logowania – Swing MVC + SwingWorker");

        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(new JLabel("Login:"));

        loginField = new JTextField();
        panel.add(loginField);


        panel.add(new JLabel("Hasło:"));
        hasloField = new JPasswordField();

        panel.add(hasloField);

        loginButton = new JButton("Zaloguj");
        panel.add(loginButton);

        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        panel.add(statusLabel);

        add(panel);
    }

    public JTextField getLoginField() {
        return loginField;
    }

    public JPasswordField getHasloField() {
        return hasloField;
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    public void ustawStatus(String msg) {
        statusLabel.setText(msg);
    }


}




