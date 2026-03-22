package com.assumptionboard.ui;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class CanvasPanel extends JPanel {
    private List<Card> cards = new ArrayList<>();
    private double zoom = 1.0;
    private Point panOffset = new Point(0,0);
    private int selectedIndex = -1;
    private Point lastPos = null;

    public CanvasPanel() {
        setPreferredSize(new Dimension(3000,2000));
        setBackground(new Color(43,43,43));
        MouseAdapter ma = new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                lastPos = e.getPoint();
                selectedIndex = findCard(e.getX(), e.getY());
                repaint();
            }
            public void mouseDragged(MouseEvent e) {
                if (selectedIndex >= 0) {
                    Card c = cards.get(selectedIndex);
                    c.x += e.getX() - lastPos.x;
                    c.y += e.getY() - lastPos.y;
                    lastPos = e.getPoint();
                    repaint();
                }
            }
            public void mouseReleased(MouseEvent e) {
                lastPos = null;
            }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        g2.translate(panOffset.x, panOffset.y);
        g2.scale(zoom, zoom);
        drawGrid(g2);
        for (int i = 0; i < cards.size(); i++) {
            drawCard(g2, cards.get(i), i == selectedIndex);
        }
    }

    void drawGrid(Graphics2D g) {
        g.setColor(new Color(60,60,60));
        for (int x = 0; x < 3000; x += 50) g.drawLine(x, 0, x, 2000);
        for (int y = 0; y < 2000; y += 50) g.drawLine(0, y, 3000, y);
    }
    
    int findCard(int mx, int my) {
        for (int i = cards.size() - 1; i >= 0; i--) {
            Card c = cards.get(i);
            if (mx >= c.x && mx <= c.x + c.w && my >= c.y && my <= c.y + c.h) return i;
        }
        return -1;
    }

    public void addCard() {
        Card c = new Card();
        c.x = 100 + cards.size() * 30;
        c.y = 100 + cards.size() * 20;
        cards.add(c);
        repaint();
    }

    public void clear() {
        cards.clear();
        selectedIndex = -1;
        repaint();
    }

    public void zoom(double factor) {
        zoom *= factor;
        if (zoom < 0.1) zoom = 0.1;
        if (zoom > 5) zoom = 5;
        repaint();
    }

    public void resetZoom() {
        zoom = 1.0;
        panOffset.setLocation(0, 0);
        repaint();
    }

    void drawCard(Graphics2D g, Card c, boolean sel) { 
        if (c.confidence >= 80) g.setColor(new Color(76,175,80));  
        else if (c.confidence >= 50) g.setColor(new Color(255,152,0));  
        else g.setColor(new Color(244,67,54)); 
        
        g.fillRoundRect((int)c.x, (int)c.y, (int)c.w, (int)c.h, 10, 10);  
        g.setColor(new Color(100,100,100));  
        g.drawRoundRect((int)c.x, (int)c.y, (int)c.w, (int)c.h, 10, 10); 
        g.setColor(Color.WHITE);  
        g.drawString(c.title, (int)c.x+10, (int)c.y+25);  
        g.drawString(c.desc, (int)c.x+10, (int)c.y+45); 
        if (sel) {  
            g.setColor(new Color(0,120,215));  
            g.drawRoundRect((int)c.x-2, (int)c.y-2, (int)c.w+4, (int)c.h+4, 12, 12);  
        }  
    }  
}