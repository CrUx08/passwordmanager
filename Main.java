import javax.swing.*;
import java.awt.*;

public class Main extends JFrame{
    private CardLayout cardLayout;
    private JPanel mainPanel;
    public Main(){
        setTitle("Password Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
       
        JPanel loginPanel = new JPanel();
        mainPanel.add(loginPanel, "Login");
       
       
        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}