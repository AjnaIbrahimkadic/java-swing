package main.ui.theme;

import javax.swing.*;
import java.awt.*;

/**
 * Klasa sadrzi sve stilove i teme za UI komponente. To ukljucuje boje, fontove i dimenzije.
 */
public class UITheme {
    // Color palette
    public static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Blue
    public static final Color PRIMARY_DARK = new Color(39, 174, 96);        // Green
    public static final Color SECONDARY_COLOR = new Color(52, 73, 94);      // Dark blue-gray
    public static final Color ACCENT_COLOR = new Color(230, 126, 34);       // Orange
    public static final Color SUCCESS_COLOR = new Color(39, 174, 96);       // Green
    public static final Color WARNING_COLOR = new Color(241, 196, 15);      // Yellow
    public static final Color DANGER_COLOR = new Color(231, 76, 60);        // Red

    public static final Color BACKGROUND_COLOR = new Color(248, 249, 250);  // Light gray
    public static final Color CARD_BACKGROUND = Color.WHITE;
    public static final Color BORDER_COLOR = new Color(222, 226, 230);      // Light border
    public static final Color TEXT_COLOR = new Color(52, 58, 64);           // Dark gray
    public static final Color TEXT_MUTED = new Color(108, 117, 125);        // Muted gray

    // Fonts
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);

    // Dimensions
    public static final int BORDER_RADIUS = 8;
    public static final int PADDING = 16;
    public static final int SMALL_PADDING = 8;
    public static final int LARGE_PADDING = 24;

    public static void setupLookAndFeel() {
        try {
            // Try to use system look and feel first
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");

            // Customize UI defaults
            UIManager.put("Button.font", BODY_FONT);
            UIManager.put("Label.font", BODY_FONT);
            UIManager.put("TextField.font", BODY_FONT);
            UIManager.put("ComboBox.font", BODY_FONT);
            UIManager.put("Table.font", BODY_FONT);
            UIManager.put("TableHeader.font", SUBTITLE_FONT);

            // Button styling
            UIManager.put("Button.background", PRIMARY_COLOR);
            UIManager.put("Button.foreground", Color.WHITE);
            UIManager.put("Button.focusPainted", false);

            // Table styling
            UIManager.put("Table.selectionBackground", PRIMARY_COLOR.brighter());
            UIManager.put("Table.selectionForeground", Color.WHITE);
            UIManager.put("Table.gridColor", BORDER_COLOR);

        } catch (Exception e) {
            System.err.println("Could not set look and feel: " + e.getMessage());
        }
    }

    public static JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(BODY_FONT);
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(SMALL_PADDING, PADDING, SMALL_PADDING, PADDING));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    public static JButton createSuccessButton(String text) {
        JButton button = createPrimaryButton(text);
        button.setBackground(SUCCESS_COLOR);
        return button;
    }

    public static JButton createDangerButton(String text) {
        JButton button = createPrimaryButton(text);
        button.setBackground(DANGER_COLOR);
        return button;
    }

    public static JPanel createCard() {
        JPanel card = new JPanel();
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(PADDING, PADDING, PADDING, PADDING)
        ));
        return card;
    }

    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(TITLE_FONT);
        label.setForeground(TEXT_COLOR);
        return label;
    }

    public static JLabel createSubtitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(SUBTITLE_FONT);
        label.setForeground(TEXT_COLOR);
        return label;
    }
}
