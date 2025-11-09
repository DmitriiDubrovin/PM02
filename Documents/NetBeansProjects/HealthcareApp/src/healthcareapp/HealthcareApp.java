package HealthcareApp;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class HealthcareApp extends JFrame {
    private ArrayList<Star> stars = new ArrayList<>();
    private Timer timer;
    private Image backgroundImage;

    public HealthcareApp() {
        setTitle("Healthcare Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        backgroundImage = new ImageIcon(getClass().getResource("/resources/background.jpg")).getImage();

        
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBackground(g);
                drawStars(g);
            }
        };
        mainPanel.setLayout(new BorderLayout());

        
        JLabel logoLabel = new JLabel();
        ImageIcon logoOriginal = new ImageIcon(getClass().getResource("/resources/logo.png")); // logo.png в src/resources

       
        int logoWidth = 200;
        int logoHeight = 200;
        Image scaledLogo = logoOriginal.getImage().getScaledInstance(logoWidth, logoHeight, Image.SCALE_SMOOTH);
        logoLabel.setIcon(new ImageIcon(scaledLogo));
        logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(logoLabel, BorderLayout.NORTH);

        
        String[] columns = {"ID", "Имя", "Возраст", "Диагноз"};
        Object[][] data = {
                {1, "Иван Иванов", 35, "ОРВИ"},
                {2, "Мария Петрова", 28, "Грипп"}
        };
        JTable table = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        
        JButton addButton = new JButton("Добавить пациента");
        addButton.addActionListener(e -> JOptionPane.showMessageDialog(this, "Функция добавления пока не реализована"));
        mainPanel.add(addButton, BorderLayout.SOUTH);

        add(mainPanel);

        
        Random rand = new Random();
        for (int i = 0; i < 50; i++) {
            stars.add(new Star(rand.nextInt(800), rand.nextInt(600), rand.nextInt(3) + 1));
        }

        
        timer = new Timer(50, e -> {
            for (Star star : stars) star.fall(getHeight());
            mainPanel.repaint();
        });
        timer.start();
    }

    
    private void drawBackground(Graphics g) {
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this); // масштабируем картинку под размер окна
    }

    
    private void drawStars(Graphics g) {
        g.setColor(Color.WHITE);
        for (Star star : stars) {
            g.fillOval(star.x, star.y, star.size, star.size);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HealthcareApp().setVisible(true));
    }
}


class Star {
    int x, y, size;

    public Star(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void fall(int height) {
        y += size;
        if (y > height) y = 0;
    }
}