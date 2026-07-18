package gui;

import controller.BorrowController;
import controller.LibraryManager;
import utils.FileHandler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class MainWindow extends JFrame {
    private final LibraryManager libraryManager;
    private final BorrowController borrowController;

    public MainWindow() {
        GuiStyles.installModernLookAndFeel();

        libraryManager = new LibraryManager();
        borrowController = new BorrowController();

        setTitle("Smart Library System");
        setSize(1100, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 94, 76));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JLabel titleLabel = new JLabel("Smart Library");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Simple catalog, borrowing, and report tools");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(228, 240, 233));

        JPanel titleColumn = new JPanel();
        titleColumn.setOpaque(false);
        titleColumn.setLayout(new BoxLayout(titleColumn, BoxLayout.Y_AXIS));
        titleColumn.add(titleLabel);
        titleColumn.add(Box.createVerticalStrut(4));
        titleColumn.add(subtitleLabel);

        headerPanel.add(titleColumn, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setForeground(new Color(32, 64, 53));

        tabbedPane.addTab("Admin", new AdminPanel(libraryManager));
        tabbedPane.addTab("Borrow", new BorrowPanel(libraryManager, borrowController));
        tabbedPane.addTab("Search", new SearchPanel(libraryManager));
        tabbedPane.addTab("Reports", new ReportPanel(libraryManager));

        add(tabbedPane, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                FileHandler.saveLibraryData(libraryManager.getLibraryDatabase());
                System.out.println("Data saved successfully. Exiting application.");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow app = new MainWindow();
            app.setVisible(true);
        });
    }
}