package main.ui.components.search;

import main.ui.theme.UITheme;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import java.awt.*;

/**
 * Reusable search panel that filters table data based on user input.
 * Supports real-time search filtering using TableRowSorter.
 */
public class SearchPanel extends JPanel {
    private JTextField searchField;
    private TableRowSorter<?> sorter;
    private JTable table;

    public SearchPanel(JTable table, TableRowSorter<?> sorter) {
        this.table = table;
        this.sorter = sorter;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(UITheme.CARD_BACKGROUND);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(UITheme.PADDING, UITheme.PADDING, UITheme.PADDING, UITheme.PADDING)
        ));

        // Search icon and label
        JLabel searchLabel = new JLabel("🔍 Pretraga:");
        searchLabel.setFont(UITheme.BODY_FONT);
        searchLabel.setForeground(UITheme.TEXT_COLOR);

        // Search text field
        searchField = new JTextField();
        searchField.setFont(UITheme.BODY_FONT);
        searchField.setPreferredSize(new Dimension(300, 35));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING, UITheme.SMALL_PADDING)
        ));

        // Add real-time search listener
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterTable();
            }
        });

        // Clear button
        JButton clearButton = UITheme.createPrimaryButton("✕");
        clearButton.setPreferredSize(new Dimension(40, 35));
        clearButton.addActionListener(e -> {
            searchField.setText("");
            filterTable();
        });

        // Add components to panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, UITheme.PADDING, 0));
        searchPanel.setOpaque(false);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(clearButton);

        add(searchPanel, BorderLayout.WEST);
    }

    private void filterTable() {
        String text = searchField.getText();
        if (text.length() == 0) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }

    /**
     * Clear search and reset filter
     */
    public void clearSearch() {
        searchField.setText("");
        filterTable();
    }

    /**
     * Get the search field for external access if needed
     */
    public JTextField getSearchField() {
        return searchField;
    }
}

