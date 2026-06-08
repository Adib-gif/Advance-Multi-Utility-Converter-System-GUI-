import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class GUI {

    public static final Color BG = new Color(4, 12, 22);
    public static final Color CARD = new Color(10, 26, 44);
    public static final Color ACC = new Color(0, 210, 230);
    public static final Color TPRI = new Color(220, 242, 255);
    public static final Color TSEC = new Color(90, 165, 195);
    public static final Color IBKG = new Color(2, 7, 16);
    public static final Color BORD = new Color(18, 65, 90);
    public static final Color GREEN = new Color(0, 255, 170);
    public static final Color ERR = new Color(255, 75, 100);

    public static final Font F_TITLE = new Font("Segoe UI", Font.BOLD, 30);
    public static final Font F_BODY = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font F_SMALL = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font F_MONO = new Font("Consolas", Font.PLAIN, 14);

    public interface ConvertFn {
        double[] apply(double value, int fromIndex);
    }

    public static JPanel buildPanel(String title, String[] fromUnits,
            String[] resultLabels, ConvertFn fn) {
        JPanel root = new JPanel(new BorderLayout(0, 24));
        root.setBackground(BG);
        root.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        JLabel titleLbl = new JLabel(String.format(
                "<html><div style='color:#00D2E6;font-size:28px;font-weight:bold;'>%s</div>"
                        + "<div style='font-size:12px;color:#5aafc3;margin-top:4px;letter-spacing:1px;'>⚗ Smart Conversion Panel</div></html>",
                title));
        titleLbl.setFont(F_TITLE);
        titleLbl.setForeground(ACC);
        root.add(titleLbl, BorderLayout.NORTH);

        JPanel inputCard = new JPanel(new GridBagLayout());
        inputCard.setBackground(CARD);

        inputCard.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORD, 3, true),
                BorderFactory.createEmptyBorder(25, 30, 25, 30)));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(8, 10, 8, 10);

        JLabel valLbl = lbl("➜ ENTER VALUE", TSEC, F_SMALL);
        JLabel fromUnitLbl = lbl("➜ FROM UNIT", TSEC, F_SMALL);
        JLabel toUnitLbl = lbl("➜ TO UNIT", TSEC, F_SMALL);
        JTextField valueField = field();
        JComboBox<String> fromCombo = combo(fromUnits);
        JComboBox<String> toCombo = combo(resultLabels);

        g.gridx = 0;
        g.gridy = 0;
        g.weightx = 0.15;
        inputCard.add(valLbl, g);
        g.gridx = 1;
        g.gridy = 0;
        g.weightx = 0.25;
        inputCard.add(valueField, g);
        g.gridx = 2;
        g.gridy = 0;
        g.weightx = 0.15;
        inputCard.add(fromUnitLbl, g);
        g.gridx = 3;
        g.gridy = 0;
        g.weightx = 0.2;
        inputCard.add(fromCombo, g);
        g.gridx = 4;
        g.gridy = 0;
        g.weightx = 0.1;
        inputCard.add(toUnitLbl, g);
        g.gridx = 5;
        g.gridy = 0;
        g.weightx = 0.15;
        inputCard.add(toCombo, g);

        JButton btn = new JButton("⚙ EXECUTE CONVERSION ⚙");
        btn.setBackground(ACC);
        btn.setForeground(new Color(2, 7, 16));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(GREEN);
                btn.setForeground(new Color(2, 7, 16));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(ACC);
                btn.setForeground(new Color(2, 7, 16));
            }
        });

        g.gridx = 0;
        g.gridy = 1;
        g.gridwidth = 6;
        g.weightx = 1.0;
        g.insets = new Insets(25, 10, 5, 10);
        inputCard.add(btn, g);

        JTextArea results = new JTextArea(8, 50);
        results.setEditable(false);
        results.setBackground(IBKG);
        results.setForeground(TPRI);
        results.setFont(F_MONO);
        results.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JScrollPane scroll = new JScrollPane(results);
        scroll.setBorder(new LineBorder(ACC, 2, true));

        JLabel status = new JLabel("READY TO CONVERT");
        status.setFont(F_SMALL);
        status.setForeground(TSEC);

        Runnable doConvert = () -> {
            String txt = valueField.getText().trim();
            if (txt.isEmpty()) {
                status.setForeground(ERR);
                status.setText("❌ ERROR: PLEASE ENTER A VALUE");
                return;
            }
            double val;
            try {
                val = Double.parseDouble(txt);
            } catch (NumberFormatException ex) {
                status.setForeground(ERR);
                status.setText("❌ ERROR: INVALID NUMERIC FORMAT");
                return;
            }

            int fromSelected = fromCombo.getSelectedIndex();
            int toSelected = toCombo.getSelectedIndex();
            if (fromSelected <= 0) {
                status.setForeground(ERR);
                status.setText("❌ ERROR: PLEASE SELECT FROM UNIT");
                return;
            }
            if (toSelected <= 0) {
                status.setForeground(ERR);
                status.setText("❌ ERROR: PLEASE SELECT TO UNIT");
                return;
            }
            int fromIdx = fromSelected - 1;
            int toIdx = toSelected - 1;

            double[] allResults;
            try {
                allResults = fn.apply(val, fromIdx);
            } catch (Exception ex) {
                status.setForeground(ERR);
                status.setText("❌ ERROR: " + ex.getMessage());
                return;
            }

            if (allResults == null || toIdx < 0 || toIdx >= allResults.length) {
                status.setForeground(ERR);
                status.setText("❌ ERROR: UNABLE TO COMPUTE RESULT");
                return;
            }

            double result = allResults[toIdx];

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("  %-20s %15s\n", "CONVERSION", "RESULT"));
            sb.append("  ").append("═".repeat(40)).append("\n\n");
            sb.append(String.format("  %-20s %15.8g\n", resultLabels[toIdx], result));
            sb.append(String.format("\n  FROM: %s → TO: %s", fromUnits[fromIdx], resultLabels[toIdx]));

            results.setText(sb.toString());
            status.setForeground(GREEN);
            status.setText("✅ CONVERSION SUCCESSFUL");
        };

        btn.addActionListener(e -> doConvert.run());
        valueField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                    doConvert.run();
            }
        });

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setBackground(BG);
        center.add(inputCard, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        center.add(status, BorderLayout.SOUTH);

        root.add(center, BorderLayout.CENTER);
        return root;
    }

    private static JLabel lbl(String t, Color c, Font f) {
        JLabel l = new JLabel(t);
        l.setFont(f);
        l.setForeground(c);
        return l;
    }

    private static JTextField field() {
        JTextField tf = new JTextField();
        tf.setBackground(IBKG);
        tf.setForeground(TPRI);
        tf.setCaretColor(ACC);
        tf.setFont(F_BODY);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORD, 2), BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        return tf;
    }

    private static JComboBox<String> combo(String[] items) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("Select unit...");
        for (String item : items) {
            model.addElement(item);
        }

        JComboBox<String> cb = new JComboBox<>(model);
        cb.setBackground(IBKG);
        cb.setForeground(TPRI);
        cb.setFont(F_BODY);
        cb.setBorder(new LineBorder(BORD, 2));
        cb.setSelectedIndex(0);
        return cb;
    }
}
