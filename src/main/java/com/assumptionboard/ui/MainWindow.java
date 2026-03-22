package com.assumptionboard.ui;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainWindow extends JFrame implements ActionListener {
    private CanvasPanel canvas;
    private JButton addBtn, clearBtn;

    public MainWindow() {
        setTitle("Assumption Board");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        canvas = new CanvasPanel();
        JScrollPane sp = new JScrollPane(canvas);
        add(sp, BorderLayout.CENTER);
        
        createToolBar();
        createMenuBar();
    }

    private void createToolBar() {
        JToolBar tb = new JToolBar();
        
        addBtn = new JButton("+ Add");
        addBtn.addActionListener(this);
        tb.add(addBtn);
        
        clearBtn = new JButton("Clear");
        clearBtn.addActionListener(this);
        tb.add(clearBtn);
        
        add(tb, BorderLayout.NORTH);
    }
    
    private void createMenuBar() {
        JMenuBar mb = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        
        JMenu editMenu = new JMenu("Edit");
        JMenuItem addItem = new JMenuItem("Add Card");
        addItem.addActionListener(this);
        editMenu.add(addItem);
        
        JMenuItem clearItem = new JMenuItem("Clear All");
        clearItem.addActionListener(this);
        editMenu.add(clearItem);
        
        mb.add(fileMenu);
        mb.add(editMenu);
        setJMenuBar(mb);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            canvas.addCard();
        } else if (e.getSource() == clearBtn) {
            canvas.clear();
        }
    }
}