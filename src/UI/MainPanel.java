package UI;
import core.SaveManager;
import utils.SaveUtils;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;

public class MainPanel extends JPanel{

    // VARIABLES
    String bakeryName;
    BigDecimal cookies;
    int cpc; // Cookies per click
    BigDecimal cps; // Cookies per second
    SaveManager save;
    ImageIcon cookieImg;
    JButton cookieBtn;
    JLabel cookieLbl;
    private JPanel leftPanel;
    private JPanel midPanel;
    private JPanel rightPanel;
    JTextField bkInput;
    JButton bkSubmit;

    // METODO PRINCIPAL
    public MainPanel() throws IOException {
        setLayout(new java.awt.BorderLayout());
        try{
            save = new SaveManager("save.ini");
        }catch(IOException e){
            e.printStackTrace();
        }
        bkInput = new JTextField();
        if (save.getFile().exists()){
            cookies = save.getBigDecimal(SaveUtils.SECTION_MAIN, SaveUtils.KEY_COOKIES, BigDecimal.ZERO);
            bakeryName = save.getString(SaveUtils.SECTION_OTHER, SaveUtils.KEY_BAKERY_NAME, "Test Bakery");
            bkInput.setText(bakeryName);
            cpc = save.getInt(SaveUtils.SECTION_MAIN, SaveUtils.KEY_CPC, 1);
            cps = save.getBigDecimal(SaveUtils.SECTION_MAIN, SaveUtils.KEY_CPS, BigDecimal.ZERO);
        }

        java.net.URL imgURL = getClass().getClassLoader().getResource("assets/perfectCookie.png");
        if(imgURL != null){
            ImageIcon originalIcon = new ImageIcon(imgURL);
            Image img = originalIcon.getImage();
            Image scaledImg = img.getScaledInstance(160, 160, Image.SCALE_SMOOTH); // ancho x alto
            cookieImg = new ImageIcon(scaledImg);
        }
        else{
            System.err.println("No se pudo cargar la imagen de la cookie!");
            cookieImg = new ImageIcon(); // icono vacío
        }
        initPanels();
        add(leftPanel, java.awt.BorderLayout.WEST);
        add(midPanel, java.awt.BorderLayout.CENTER);
        add(rightPanel, java.awt.BorderLayout.EAST);
        leftPanel.setPreferredSize(new java.awt.Dimension(200, 0));   // ancho fijo, altura se ajusta
        rightPanel.setPreferredSize(new java.awt.Dimension(200, 0));

    }

    private void initPanels() {
        leftPanel = new JPanel();
        midPanel = new JPanel();
        rightPanel = new JPanel();

        // Usar BoxLayout vertical para apilar componentes
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // Label superior
        cookieLbl = new JLabel(cookies.toPlainString());
        cookieLbl.setAlignmentX(CENTER_ALIGNMENT); // centrar horizontalmente
        cookieLbl.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24)); // 24 puntos
        leftPanel.add(cookieLbl);

        // Segunda label debajo
        JLabel secondLbl = new JLabel("CPS: " + cps);
        secondLbl.setAlignmentX(CENTER_ALIGNMENT);
        secondLbl.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20)); // 20 puntos
        leftPanel.add(secondLbl);

        // Espacio entre labels y botón
        leftPanel.add(Box.createVerticalStrut(20));

        // Botón de la cookie
        cookieBtn = new JButton(cookieImg);
        cookieBtn.setAlignmentX(CENTER_ALIGNMENT);
        leftPanel.add(cookieBtn);

        // ActionListener para actualizar cookies
        cookieBtn.addActionListener(e -> {
            cookies = cookies.add(BigDecimal.valueOf(cpc));
            cookieLbl.setText(cookies.toPlainString());
            save.setBigNumber(SaveUtils.SECTION_MAIN, SaveUtils.KEY_COOKIES, cookies);
        });
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.X_AXIS));

        bkInput = new JTextField(bakeryName);
        bkInput.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
        bkInput.setAlignmentX(CENTER_ALIGNMENT);
        bkInput.setMaximumSize(new Dimension(200, 40));
        inputPanel.add(bkInput);

        bkSubmit = new JButton("Submit");
        bkSubmit.setAlignmentX(RIGHT_ALIGNMENT);
        inputPanel.add(bkSubmit);

        bkSubmit.addActionListener(e ->{
            bakeryName = bkInput.getText();
            if (bakeryName.trim().isEmpty()){ // comprobar si esta vacio
                JOptionPane.showMessageDialog(null, "No puedes tener un nombre vacio", "ERROR",  JOptionPane.ERROR_MESSAGE);
                bakeryName = "Default bakery";
                bkInput.setText(bakeryName);
            }
            else {
                bakeryName = bkInput.getText();
                bkInput.setText(bakeryName);
                save.setString(SaveUtils.SECTION_OTHER, SaveUtils.KEY_BAKERY_NAME, bakeryName);
            }
        });
        inputPanel.setAlignmentX(CENTER_ALIGNMENT);
        leftPanel.add(inputPanel);


    }
}
