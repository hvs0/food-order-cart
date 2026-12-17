package com.hvs0.foodordercart;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

/**
 * Swing window for {@link Cart}: pick dishes from the menu, see the order and its total.
 */
public class Main extends JFrame {

    private static final Map<String, BigDecimal> MENU = new LinkedHashMap<>();
    static {
        MENU.put("Margherita pizza", new BigDecimal("9.50"));
        MENU.put("Veggie burger", new BigDecimal("7.25"));
        MENU.put("Caesar salad", new BigDecimal("6.00"));
        MENU.put("Iced tea", new BigDecimal("2.50"));
    }

    private final Cart cart = new Cart(new BigDecimal("0.08"));
    private final JList<String> menuList = new JList<>();
    private final JSpinner quantity = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private final JTextArea summary = new JTextArea(12, 36);

    public Main() {
        super("Food Order");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        DefaultListModel<String> items = new DefaultListModel<>();
        for (Map.Entry<String, BigDecimal> e : MENU.entrySet()) {
            items.addElement(e.getKey() + "  " + e.getValue());
        }
        menuList.setModel(items);
        menuList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        summary.setEditable(false);

        JPanel addRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addRow.add(new JLabel("Quantity:"));
        addRow.add(quantity);
        JButton add = new JButton("Add to order");
        add.addActionListener(e -> addSelected());
        addRow.add(add);

        JButton checkout = new JButton("Checkout");
        checkout.addActionListener(e -> showTotals());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(checkout);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        root.add(new JScrollPane(menuList), BorderLayout.WEST);
        JPanel right = new JPanel(new BorderLayout(6, 6));
        right.add(addRow, BorderLayout.NORTH);
        right.add(new JScrollPane(summary), BorderLayout.CENTER);
        right.add(bottom, BorderLayout.SOUTH);
        root.add(right, BorderLayout.CENTER);
        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
    }

    private void addSelected() {
        int index = menuList.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "Choose a dish first.");
            return;
        }
        String dish = (String) MENU.keySet().toArray()[index];
        cart.add(dish, MENU.get(dish), (Integer) quantity.getValue());
        refreshSummary();
    }

    private void refreshSummary() {
        StringBuilder sb = new StringBuilder();
        cart.lines().forEach((dish, qty) -> sb.append(qty).append(" x ").append(dish).append('\n'));
        if (sb.length() == 0) {
            sb.append("Your order is empty.\n");
        }
        sb.append("\nSubtotal: ").append(cart.subtotal())
                .append("\nTax (8%): ").append(cart.tax())
                .append("\nTotal: ").append(cart.total());
        summary.setText(sb.toString());
    }

    private void showTotals() {
        refreshSummary();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
