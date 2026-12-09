import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class WeatherGUI {

    // styles any button: color, hover color, white bold text, hand cursor
    static void styleButton(JButton b, Color normal, Color hover) {
        b.setBackground(normal);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(9, 20, 9, 20));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        float[] progress = {0f};          // 0 = normal color, 1 = hover color
        boolean[] hovering = {false};     // is the mouse on the button?

        javax.swing.Timer timer = new javax.swing.Timer(15, null);
        timer.addActionListener(e -> {
            if (hovering[0]) progress[0] = Math.min(1f, progress[0] + 0.1f);
            else progress[0] = Math.max(0f, progress[0] - 0.1f);
            b.setBackground(blend(normal, hover, progress[0]));
            if (progress[0] == 0f || progress[0] == 1f) timer.stop();
        });

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { hovering[0] = true; timer.start(); }
            public void mouseExited(MouseEvent e) { hovering[0] = false; timer.start(); }
        });
    }

    static Color blend(Color a, Color b, float t) {
        int r = (int) (a.getRed() + (b.getRed() - a.getRed()) * t);
        int g = (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t);
        int bl = (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t);
        return new Color(r, g, bl);
    }


    static void showFlag(JLabel flagLabel, String code) {
        flagLabel.setIcon(null);
        if (code == null || code.isEmpty()) return;
        try {
            String url = countryAPI.getFlag(code);
            if (url == null) return;
            Image img = javax.imageio.ImageIO.read(java.net.URI.create(url).toURL());
            if (img == null) return;
            flagLabel.setIcon(new ImageIcon(img.getScaledInstance(96, -1, Image.SCALE_SMOOTH)));
        } catch (Exception ex) {
            flagLabel.setIcon(null);
        }
    }


    public static void main(String[] args) throws Exception {
        Color bg = new Color(241, 245, 249);      // light background
        Color dark = new Color(30, 41, 59);       // dark blue-gray
        Color line = new Color(203, 213, 225);    // soft gray outline

        JFrame frame = new JFrame("Weather Tracker");

        // ---------- title bar ----------
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        header.setBackground(dark);
        JLabel title = new JLabel("Weather Tracker");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.add(title);

        // ---------- input row ----------
        JLabel cityLabel = new JLabel("Enter city:");
        cityLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cityLabel.setForeground(dark);

        JTextField textBox = new JTextField(15);
        textBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));

        JButton button = new JButton("Search");
        JButton clearButton = new JButton("Clear history");
        JButton History = new JButton("Show history");
        styleButton(button, new Color(59, 130, 246), new Color(37, 99, 235));
        styleButton(clearButton, new Color(239, 68, 68), new Color(220, 38, 38));
        styleButton(History, new Color(100, 116, 139), new Color(71, 85, 105));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        topPanel.setBackground(bg);
        topPanel.add(cityLabel);
        topPanel.add(textBox);
        topPanel.add(button);
        topPanel.add(clearButton);
        topPanel.add(History);

        JPanel north = new JPanel(new BorderLayout());
        north.add(header, BorderLayout.NORTH);
        north.add(topPanel, BorderLayout.CENTER);

        // ---------- table ----------
        String[] columns = {"City", "Temp", "Wind", "Time"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setGridColor(line);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(dark);

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(dark);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font("Segoe UI", Font.BOLD, 14));
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getTableHeader().setDefaultRenderer(headerRenderer);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < columns.length; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(line));
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(bg);
        center.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        center.add(scroll, BorderLayout.CENTER);

        // ---------- result card ----------
        JLabel result = new JLabel("Search a city to see the weather", SwingConstants.CENTER);
        result.setFont(new Font("Segoe UI", Font.BOLD, 18));
        result.setForeground(dark);

        result.setForeground(dark);

        JLabel flagLabel = new JLabel();                                                   // add
        flagLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));




        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(line),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        card.add(flagLabel, BorderLayout.WEST);
        card.add(result, BorderLayout.CENTER);

        JPanel south = new JPanel(new BorderLayout());
        south.setBackground(bg);
        south.setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));
        south.add(card, BorderLayout.CENTER);

        // ---------- actions (same as before) ----------
        button.addActionListener(e -> {
            result.setText(CityWeather.getWeather(textBox.getText().trim()));
            WeatherDB.loadHistory(model);
            showFlag(flagLabel, CityWeather.lastCountryCode);
        });
        textBox.addActionListener(e -> button.doClick());   // pressing Enter also searches

        clearButton.addActionListener(e -> {
            WeatherDB.clearHistory();
            WeatherDB.loadHistory(model);

        });

        History.addActionListener(e -> WeatherDB.loadHistory(model));

        WeatherDB.createTable();
        WeatherDB.loadHistory(model);   // show saved history when the window opens

        // ---------- put it all on the window ----------
        frame.getContentPane().setBackground(bg);
        frame.setLayout(new BorderLayout());
        frame.add(north, BorderLayout.NORTH);
        frame.add(center, BorderLayout.CENTER);
        frame.add(south, BorderLayout.SOUTH);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 650);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}