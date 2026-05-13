import javax.swing.*;
import java.awt.*;


public class PanelColor extends JPanel {
    private Color colorSeleccionado;

    public PanelColor() {
        this.colorSeleccionado = Color.WHITE; // Color inicial
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();

        g.setColor(colorSeleccionado);
        g.fillRect(0, 0, width, height);
    }

    public void setColor(Color color) {
        this.colorSeleccionado = color;
        repaint(); // Repinta el panel para reflejar el cambio de color
    }
}

