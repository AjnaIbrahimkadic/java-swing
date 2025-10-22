package main.ui;

import main.ui.kavez.KavezUI;
import main.ui.radnici.RadniciUI;
import main.ui.zivotinje.ZivotinjeUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class IndexUI {
    private JFrame mainFrame;
    private JLabel headerLabel;
    private JLabel statusLabel;
    private JPanel controlPanel;

    public IndexUI() {
        prepareGUI();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Zooloski vrt");
        mainFrame.setSize(800, 800);
        mainFrame.setLayout(new GridLayout(3, 1));

        headerLabel = new JLabel("Izaberi kategoriju da nastavis", SwingConstants.CENTER);
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setSize(350, 100);

        mainFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });

        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        mainFrame.add(headerLabel);
        mainFrame.add(controlPanel);
        mainFrame.add(statusLabel);
        mainFrame.setVisible(true);
    }

    public void showUI() {
        for (EntryPoints value : EntryPoints.values()) {
            JButton button = new JButton(value.getLabel());
            button.setActionCommand(value.name());
            button.addActionListener(new ButtonClickListener());

            controlPanel.add(button);
        }

        mainFrame.setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            EntryPoints entryPoint = EntryPoints.valueOf(command);
            mainFrame.dispose();

            JFrame newFrame = switch (entryPoint) {
                case ZIVOTINJE -> new ZivotinjeUI();
                case KAVEZI -> new KavezUI();
                case RADNICI -> new RadniciUI();
            };

            newFrame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            newFrame.setSize(800, 800);
            newFrame.setVisible(true);

            newFrame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent windowEvent) {
                    mainFrame.setVisible(true);
                }
            });
        }
    }
}
