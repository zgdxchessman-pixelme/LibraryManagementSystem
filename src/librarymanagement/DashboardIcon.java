/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagement;

import javax.swing.*;
import java.awt.*;

public class DashboardIcon implements Icon {

    private String type;

    public DashboardIcon(String type) {
        this.type = type;
    }

    @Override
    public int getIconWidth() {
        return 35;
    }

    @Override
    public int getIconHeight() {
        return 35;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setStroke(new BasicStroke(3));
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        switch (type) {

            case "books":
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(x + 3, y + 5, 27, 7, 4, 4);
                g2.fillRoundRect(x + 5, y + 14, 27, 7, 4, 4);
                g2.fillRoundRect(x + 2, y + 23, 29, 7, 4, 4);
                break;

            case "students":
                g2.setColor(Color.WHITE);
                g2.fillOval(x + 11, y + 2, 14, 14);
                g2.fillRoundRect(x + 5, y + 18, 26, 15, 10, 10);
                break;

            case "issue":
                g2.setColor(Color.WHITE);
                g2.drawRoundRect(x + 3, y + 3, 20, 27, 3, 3);
                g2.drawLine(x + 9, y + 11, x + 18, y + 11);
                g2.drawLine(x + 9, y + 17, x + 18, y + 17);
                g2.drawLine(x + 15, y + 24, x + 30, y + 24);
                g2.drawLine(x + 24, y + 18, x + 30, y + 24);
                g2.drawLine(x + 24, y + 30, x + 30, y + 24);
                break;

            case "return":
                g2.setColor(Color.WHITE);
                g2.drawArc(x + 4, y + 5, 27, 25, 40, 290);
                g2.drawLine(x + 5, y + 5, x + 5, y + 15);
                g2.drawLine(x + 5, y + 5, x + 15, y + 5);
                break;

            case "search":
                g2.setColor(Color.WHITE);
                g2.drawOval(x + 3, y + 2, 21, 21);
                g2.drawLine(x + 21, y + 21, x + 32, y + 32);
                break;

            case "logout":
                g2.setColor(Color.WHITE);
                g2.drawOval(x + 3, y + 3, 28, 28);
                g2.drawLine(x + 17, y + 1, x + 17, y + 18);
                break;
        }

        g2.dispose();
    }
}

