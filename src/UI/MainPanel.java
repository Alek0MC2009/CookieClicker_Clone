package UI;

import core.SaveManager;
import core.Update;
import utils.SaveUtils;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainPanel extends JPanel {

    // VARIABLES
    String bakeryName;
    BigDecimal cookies;
    int cpc; // Cookies per click
    BigDecimal cps; // Cookies per second
    SaveManager save;
    ImageIcon cookieImg;
    JLabel cookieLbl;
    private JLabel cookieImageLbl;
    private JPanel leftPanel;
    private JPanel midPanel;
    private JPanel rightPanel;
    JTextField bkInput;
    JButton bkSubmit;
    JLabel versionLabel;

    Update updater;

    // CONSTRUCTOR
    public MainPanel() throws IOException {
        setLayout(new BorderLayout());

        // Inicializar SaveManager
        save = new SaveManager("save.ini");

        // Cargar datos guardados
        cookies = save.getBigDecimal(SaveUtils.SECTION_MAIN, SaveUtils.KEY_COOKIES, BigDecimal.ZERO);
        bakeryName = save.getString(SaveUtils.SECTION_OTHER, SaveUtils.KEY_BAKERY_NAME, "Test Bakery");
        cpc = save.getInt(SaveUtils.SECTION_MAIN, SaveUtils.KEY_CPC, 1);
        cps = save.getBigDecimal(SaveUtils.SECTION_MAIN, SaveUtils.KEY_CPS, BigDecimal.ZERO);

        // Imagen de la cookie
        java.net.URL imgURL = getClass().getClassLoader().getResource("assets/perfectCookie.png");
        if (imgURL != null) {
            ImageIcon originalIcon = new ImageIcon(imgURL);
            Image img = originalIcon.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
            cookieImg = new ImageIcon(img);
        } else {
            System.err.println("No se pudo cargar la imagen de la cookie!");
            cookieImg = new ImageIcon(); // icono vacío
        }

        // Inicializar panels
        initPanels();

        add(leftPanel, BorderLayout.WEST);
        add(midPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
        leftPanel.setPreferredSize(new Dimension(200, 0));
        rightPanel.setPreferredSize(new Dimension(200, 0));

        // Inicializar Update
        updater = new Update(cookies, cps, cookieLbl, save);
        updater.start();
    }

    private void initPanels() {
        leftPanel = new JPanel();
        midPanel = new JPanel();
        rightPanel = new JPanel();

        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // -----------------------------
        // Input + Submit ARRIBA
        // -----------------------------
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.X_AXIS));

        bkInput = new JTextField(bakeryName);
        bkInput.setFont(new Font("Arial", Font.BOLD, 18));
        bkInput.setMaximumSize(new Dimension(120, 30));
        inputPanel.add(bkInput);
        inputPanel.add(Box.createHorizontalStrut(5));

        bkSubmit = new JButton("Submit");
        bkSubmit.setFont(new Font("Arial", Font.PLAIN, 14));
        inputPanel.add(bkSubmit);

        bkSubmit.addActionListener(e -> {
            bakeryName = bkInput.getText();
            if (bakeryName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "No puedes tener un nombre vacío", "ERROR", JOptionPane.ERROR_MESSAGE);
                bakeryName = "Default Bakery";
                bkInput.setText(bakeryName);
            } else {
                bkInput.setText(bakeryName);
                save.setString(SaveUtils.SECTION_OTHER, SaveUtils.KEY_BAKERY_NAME, bakeryName);
            }
        });

        inputPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(inputPanel);
        leftPanel.add(Box.createVerticalStrut(20));

        // -----------------------------
        // Label superior: cookies
        // -----------------------------
        cookieLbl = new JLabel(cookies.toPlainString());
        cookieLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        cookieLbl.setFont(new Font("Arial", Font.BOLD, 24));
        leftPanel.add(cookieLbl);

        // Label CPS
        JLabel cpsLabel = new JLabel("CPS: " + cps);
        cpsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cpsLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        leftPanel.add(cpsLabel);
        leftPanel.add(Box.createVerticalStrut(20));

        // -----------------------------
        // Cookie image como JLabel
        // -----------------------------
        cookieImageLbl = new JLabel(cookieImg);
        cookieImageLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        leftPanel.add(cookieImageLbl);

        cookieImageLbl.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cookies = cookies.add(BigDecimal.valueOf(cpc));
                cookieLbl.setText(cookies.toPlainString());
                save.setBigNumber(SaveUtils.SECTION_MAIN, SaveUtils.KEY_COOKIES, cookies);
            }
        });

        leftPanel.add(Box.createVerticalGlue());

        // -----------------------------
        // Label versión abajo izquierda
        // -----------------------------
        versionLabel = new JLabel("alpha 0.0.1");
        versionLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        versionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        leftPanel.add(versionLabel);
    }
}
