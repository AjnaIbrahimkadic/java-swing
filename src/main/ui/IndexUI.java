package main.ui;

import main.data.radnik.Radnik;
import main.data.radnik.RadnikService;
import main.data.zivotinja.Zivotinja;
import main.data.zivotinja.ZivotinjaService;
import main.ui.kavez.KavezUI;
import main.ui.radnici.RadniciUI;
import main.ui.raspored.RasporedUI;
import main.ui.theme.UITheme;
import main.ui.zivotinje.ZivotinjeUI;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Glavna pocetna stranica aplikacije sa izborom kategorija za upravljanje.
 */
public class IndexUI {
    private JFrame mainFrame;

    public IndexUI() {
        UITheme.setupLookAndFeel();
        prepareGUI();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("🦁 Zoo Management System");
        mainFrame.setSize(900, 700);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null); // Center on screen

        // Set background
        mainFrame.getContentPane().setBackground(UITheme.BACKGROUND_COLOR);
        mainFrame.setLayout(new BorderLayout());

        // Create header panel
        JPanel headerPanel = createHeaderPanel();

        // Create main content panel
        JPanel contentPanel = createContentPanel();

        // Create footer panel
        JPanel footerPanel = createFooterPanel();

        mainFrame.add(headerPanel, BorderLayout.NORTH);
        mainFrame.add(contentPanel, BorderLayout.CENTER);
        mainFrame.add(footerPanel, BorderLayout.SOUTH);

        mainFrame.setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.LARGE_PADDING, UITheme.LARGE_PADDING, UITheme.LARGE_PADDING, UITheme.LARGE_PADDING));

        JLabel titleLabel = new JLabel("🦁 Zoo Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Upravljanje životinjama, kavezima i osobljem", SwingConstants.CENTER);
        subtitleLabel.setFont(UITheme.SUBTITLE_FONT);
        subtitleLabel.setForeground(Color.WHITE.darker());

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);

        headerPanel.add(titlePanel, BorderLayout.CENTER);
        return headerPanel;
    }

    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(UITheme.BACKGROUND_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.LARGE_PADDING, UITheme.LARGE_PADDING, UITheme.LARGE_PADDING, UITheme.LARGE_PADDING));

        // Quick search panel
        JPanel searchPanel = createQuickSearchPanel();

        JLabel instructionLabel = UITheme.createSubtitleLabel("Izaberite kategoriju za upravljanje:");
        instructionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        instructionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, UITheme.LARGE_PADDING, 0));

        // Create cards panel
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, UITheme.PADDING, UITheme.PADDING));
        cardsPanel.setOpaque(false);

        for (EntryPoints entry : EntryPoints.values()) {
            JPanel card = createMenuCard(entry);
            cardsPanel.add(card);
        }

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(searchPanel, BorderLayout.NORTH);
        topPanel.add(instructionLabel, BorderLayout.SOUTH);

        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(cardsPanel, BorderLayout.CENTER);

        return contentPanel;
    }

    private JPanel createQuickSearchPanel() {
        JPanel searchPanel = UITheme.createCard();
        searchPanel.setLayout(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.PRIMARY_COLOR, 2),
                BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING)
        ));

        // Title
        JLabel titleLabel = new JLabel("🔍 Brza pretraga", SwingConstants.LEFT);
        titleLabel.setFont(UITheme.SUBTITLE_FONT);
        titleLabel.setForeground(UITheme.TEXT_COLOR);

        // Search input area
        JPanel inputPanel = new JPanel(new BorderLayout(UITheme.PADDING, 0));
        inputPanel.setOpaque(false);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, 0, 0, 0));

        // Search field
        JTextField searchField = new JTextField();
        searchField.setFont(UITheme.BODY_FONT);
        searchField.setPreferredSize(new Dimension(400, 35));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING)
        ));

        // Search type combo
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"Životinja", "Radnik"});
        typeCombo.setFont(UITheme.BODY_FONT);
        typeCombo.setPreferredSize(new Dimension(150, 35));

        // Search button
        JButton searchButton = UITheme.createSuccessButton("🔍 Pretrazi");
        searchButton.setPreferredSize(new Dimension(140, 35));

        // Results panel
        JTextArea resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        resultsArea.setFont(UITheme.BODY_FONT);
        resultsArea.setLineWrap(true);
        resultsArea.setWrapStyleWord(true);
        resultsArea.setBackground(Color.WHITE);
        resultsArea.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1));

        JScrollPane resultsScroll = new JScrollPane(resultsArea);
        resultsScroll.setPreferredSize(new Dimension(0, 100));

        // Search action
        searchButton.addActionListener(e -> {
            String searchText = searchField.getText().trim();
            String type = (String) typeCombo.getSelectedItem();

            if (searchText.isEmpty()) {
                resultsArea.setText("Unesite tekst za pretragu");
                return;
            }

            StringBuilder results = new StringBuilder();

            if ("Životinja".equals(type)) {
                List<Zivotinja> matching = ZivotinjaService.getInstance().search(searchText);

                if (matching.isEmpty()) {
                    results.append("Nema pronađenih životinja sa terminom: ").append(searchText);
                } else {
                    results.append("Pronađeno ").append(matching.size()).append(" životinja(a):\n\n");
                    for (Zivotinja z : matching) {
                        results.append("• ").append(z.getIme())
                                .append(" (ID: ").append(z.getMbr()).append(")")
                                .append(" - Vrsta: ").append(z.getIdVrste())
                                .append(" - Kavez: ").append(z.getBrKav())
                                .append(" - Pol: ").append(z.getPol())
                                .append(" - Br. Kart.: ").append(z.getBrKart())
                                .append("\n");
                    }
                }
            } else {
                List<Radnik> matching = RadnikService.getInstance().search(searchText);

                if (matching.isEmpty()) {
                    results.append("Nema pronađenih radnika sa terminom: ").append(searchText);
                } else {
                    results.append("Pronađeno ").append(matching.size()).append(" radnika/radnice:\n\n");
                    for (Radnik r : matching) {
                        results.append("• ").append(r.getImeUp()).append(" ").append(r.getPrezUp())
                                .append(" (ID: ").append(r.getMbrUp()).append(")")
                                .append(" - JMBG: ").append(r.getJmbg())
                                .append(" - Zvanje: ").append(r.getZvanje())
                                .append("\n");
                    }
                }
            }

            resultsArea.setText(results.toString());
        });

        // Search on Enter key
        searchField.addActionListener(e -> searchButton.doClick());

        inputPanel.add(new JLabel("Pretraga:"), BorderLayout.WEST);
        inputPanel.add(searchField, BorderLayout.CENTER);
        inputPanel.add(typeCombo, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(searchButton);
        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        searchPanel.add(titleLabel, BorderLayout.NORTH);
        searchPanel.add(inputPanel, BorderLayout.CENTER);
        searchPanel.add(resultsScroll, BorderLayout.SOUTH);

        return searchPanel;
    }

    private JPanel createMenuCard(EntryPoints entry) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(UITheme.CARD_BACKGROUND);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 2),
                BorderFactory.createEmptyBorder(UITheme.LARGE_PADDING, UITheme.PADDING, UITheme.LARGE_PADDING, UITheme.PADDING)
        ));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Add hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(UITheme.PRIMARY_COLOR.brighter().brighter());
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UITheme.PRIMARY_COLOR, 2),
                        BorderFactory.createEmptyBorder(UITheme.LARGE_PADDING, UITheme.PADDING, UITheme.LARGE_PADDING, UITheme.PADDING)
                ));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(UITheme.CARD_BACKGROUND);
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 2),
                        BorderFactory.createEmptyBorder(UITheme.LARGE_PADDING, UITheme.PADDING, UITheme.LARGE_PADDING, UITheme.PADDING)
                ));
            }
        });

        // Icon and title
        String icon = getIconForEntry(entry);
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));

        JLabel titleLabel = new JLabel(entry.getLabel(), SwingConstants.CENTER);
        titleLabel.setFont(UITheme.SUBTITLE_FONT);
        titleLabel.setForeground(UITheme.TEXT_COLOR);

        JLabel descLabel = new JLabel(getDescriptionForEntry(entry), SwingConstants.CENTER);
        descLabel.setFont(UITheme.SMALL_FONT);
        descLabel.setForeground(UITheme.TEXT_MUTED);

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(titleLabel, BorderLayout.CENTER);
        textPanel.add(descLabel, BorderLayout.SOUTH);

        card.add(iconLabel, BorderLayout.NORTH);
        card.add(textPanel, BorderLayout.CENTER);

        // Add click listener
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                openWindow(entry);
            }
        });

        return card;
    }

    private String getIconForEntry(EntryPoints entry) {
        return switch (entry) {
            case ZIVOTINJE -> "🦁";
            case KAVEZI -> "🏠";
            case RADNICI -> "👨‍💼";
            case RASPORED -> "📅";
        };
    }

    private String getDescriptionForEntry(EntryPoints entry) {
        return switch (entry) {
            case ZIVOTINJE -> "Upravljanje životinjama";
            case KAVEZI -> "Upravljanje kavezima";
            case RADNICI -> "Upravljanje osobljem";
            case RASPORED -> "Pregled rasporeda rada";
        };
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(UITheme.SECONDARY_COLOR);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING));

        JLabel footerLabel = new JLabel("© 2025 Zoo Management System");
        footerLabel.setFont(UITheme.SMALL_FONT);
        footerLabel.setForeground(Color.WHITE);

        footerPanel.add(footerLabel);
        return footerPanel;
    }

    private void openWindow(EntryPoints entry) {
        SwingUtilities.invokeLater(() -> {
            switch (entry) {
                case ZIVOTINJE -> new ZivotinjeUI().setVisible(true);
                case KAVEZI -> new KavezUI().setVisible(true);
                case RADNICI -> new RadniciUI().setVisible(true);
                case RASPORED -> new RasporedUI().setVisible(true);
            }
        });
    }

    public void showUI() {
        // Method kept for compatibility but content moved to constructor
    }
}
