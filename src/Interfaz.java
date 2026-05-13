import javax.swing.*;
import java.awt.*;

public class Interfaz extends JFrame {

    private PanelColor panelColor;
    private JComboBox<String> listaColores;

    public Interfaz() {
        setTitle("AppletInterfaz");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
        agregarEventos();
    }

    private void inicializarComponentes() {
        // Lista de colores
        String[] colores = {
                "Gray", "Dark Gray", "Cyan", "Black",
                "Red", "Blue", "Green", "Yellow",
                "Orange", "Pink", "Magenta", "White"
        };

        listaColores = new JComboBox<>(colores);

        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSuperior.add(listaColores);
        add(panelSuperior, BorderLayout.NORTH);

        panelColor = new PanelColor();
        add(panelColor, BorderLayout.CENTER);

        // Inicializa el panel con el primer color de la lista
        panelColor.setColor(obtenerColor((String) listaColores.getSelectedItem()));

    }

    private void agregarEventos() {
        listaColores.addActionListener(e -> {
            String colorNombre = (String) listaColores.getSelectedItem();
            Color color = obtenerColor(colorNombre);
            panelColor.setColor(color);
        });
    }

    private Color obtenerColor(String nombre) {
        switch (nombre) {
            case "Gray":     return Color.GRAY;
            case "Dark Gray": return Color.DARK_GRAY;
            case "Cyan":     return Color.CYAN;
            case "Black":    return Color.BLACK;
            case "Red":      return Color.RED;
            case "Blue":     return Color.BLUE;
            case "Green":    return Color.GREEN;
            case "Yellow":   return Color.YELLOW;
            case "Orange":   return Color.ORANGE;
            case "Pink":     return Color.PINK;
            case "Magenta":  return Color.MAGENTA;
            case "White":    return Color.WHITE;
            default:         return Color.WHITE;
        }
    }
}
