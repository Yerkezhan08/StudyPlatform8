
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Study Platform");
            frame.setSize(800, 550);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JPanel panel = new JPanel(new BorderLayout(15, 15));
            panel.setBackground(new Color(240, 245, 250));
            panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

            JLabel title = new JLabel("Online Learning Platform");
            title.setFont(new Font("Arial", Font.BOLD, 26));

            JLabel subtitle = new JLabel("Сабақтарды басқару жүйесі");
            subtitle.setFont(new Font("Arial", Font.PLAIN, 16));

            JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
            header.setOpaque(false);
            header.add(title);
            header.add(subtitle);

            JLabel welcome = new JLabel(
                "Оқу платформасына қош келдіңіз!",
                SwingConstants.CENTER
            );
            welcome.setFont(new Font("Arial", Font.BOLD, 22));

            panel.add(header, BorderLayout.NORTH);
            panel.add(welcome, BorderLayout.CENTER);

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}
