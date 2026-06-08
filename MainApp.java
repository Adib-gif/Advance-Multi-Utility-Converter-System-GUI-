import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainApp {

    private static final String SCREEN_REGISTER = "REGISTER";
    private static final String SCREEN_LOGIN = "LOGIN";
    private static final String SCREEN_FORGOT = "FORGOT_PASSWORD";
    private static final String SCREEN_SELECTOR = "SELECTOR";
    private static final String SCREEN_CONVERTER = "CONVERSION";

    private JFrame frame;
    private CardLayout cards;
    private JPanel rootPanel;

    private JTextField regUsername;
    private JTextField regEmail;
    private JTextField regMobile;
    private JPasswordField regPassword;
    private JLabel regStatus;

    private JTextField loginIdentity;
    private JPasswordField loginPassword;
    private JLabel loginStatus;

    private JTextField forgotEmail;
    private JPasswordField forgotPassword;
    private JPasswordField forgotConfirm;
    private JLabel forgotStatus;

    private JLabel selectorTitle;
    private JLabel selectorStatus;

    private JPanel converterHost;
    private CardLayout converterCards;

    private final Map<String, Converter> converters = new LinkedHashMap<>();
    private final Map<String, String> converterIcons = new LinkedHashMap<>();
    private String activeUser;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().init());
    }

    private void init() {
        setupConverters();

        frame = new JFrame("Advance Multi-Utility Converter System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 720);
        frame.setMinimumSize(new Dimension(920, 660));
        frame.setLocationRelativeTo(null);

        cards = new CardLayout();
        rootPanel = new JPanel(cards);

        rootPanel.add(buildRegisterScreen(), SCREEN_REGISTER);
        rootPanel.add(buildLoginScreen(), SCREEN_LOGIN);
        rootPanel.add(buildForgotPasswordScreen(), SCREEN_FORGOT);
        rootPanel.add(buildSelectorScreen(), SCREEN_SELECTOR);
        rootPanel.add(buildConverterScreen(), SCREEN_CONVERTER);

        frame.setContentPane(rootPanel);
        frame.setVisible(true);
        cards.show(rootPanel, SCREEN_REGISTER);
    }

    private void setupConverters() {
        converters.put("Angle", new AngleConverter());
        converters.put("Area", new AreaConverter());
        converters.put("Currency", new CurrencyConverter());
        converters.put("Distance", new DistanceCalculator());
        converters.put("Energy", new EnergyConverter());
        converters.put("Mass", new MassConverter());
        converters.put("Temperature", new TemperatureConverter());
        converters.put("Time", new TimeConverter());

        converterIcons.put("Angle", "∠");
        converterIcons.put("Area", "▣");
        converterIcons.put("Currency", "$");
        converterIcons.put("Distance", "↔");
        converterIcons.put("Energy", "⚡");
        converterIcons.put("Mass", "⚖");
        converterIcons.put("Temperature", "°");
        converterIcons.put("Time", "⏱");
    }

    private JPanel buildRegisterScreen() {

        regUsername = inputField("e.g.  john_doe");
        regEmail = inputField("e.g.  john@email.com");
        regMobile = inputField("e.g.  01711223344");
        regPassword = passwordField();
        regStatus = statusLabel("Please fill in all fields to create your account.");

        JButton btnRegister = accentButton("Create Account");
        JButton btnToLogin = linkButton("Already have an account?  Login →");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(GUI.CARD);

        GridBagConstraints g = gbc();
        int row = 0;
        formLabel(form, g, row++, "  👤   Username");
        formField(form, g, row++, regUsername);
        formLabel(form, g, row++, "  ✉   Email Address");
        formField(form, g, row++, regEmail);
        formLabel(form, g, row++, "  📱   Mobile Number");
        formField(form, g, row++, regMobile);
        formLabel(form, g, row++, "  🔑   Password");
        formField(form, g, row++, regPassword);

        g.gridy = row++;
        g.gridx = 0;
        g.insets = new Insets(20, 10, 4, 10);
        form.add(btnRegister, g);
        g.gridy = row++;
        g.insets = new Insets(4, 10, 4, 10);
        form.add(btnToLogin, g);
        g.gridy = row;
        g.insets = new Insets(4, 10, 10, 10);
        form.add(regStatus, g);

        JPanel card = centeredCard(form, "🔐  Create Your Account",
                "Join Advance Multi-Utility Converter System — fill all four fields below");
        btnRegister.addActionListener(e -> doRegister());
        regPassword.addActionListener(e -> doRegister());
        btnToLogin.addActionListener(e -> goTo(SCREEN_LOGIN));

        return card;
    }

    private JPanel buildLoginScreen() {
        loginIdentity = inputField("Username  /  Email  /  Mobile Number");
        loginPassword = passwordField();
        loginStatus = statusLabel("Enter your credentials to continue.");

        JButton btnLogin = accentButton("Login");
        JButton btnToRegister = linkButton("← Don't have an account?  Register");
        JButton btnForgotPassword = linkButton("Forgot Password?  ⟳");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(GUI.CARD);

        GridBagConstraints g = gbc();
        int row = 0;
        formLabel(form, g, row++, "  👤   Username / Email / Mobile");
        formField(form, g, row++, loginIdentity);
        formLabel(form, g, row++, "  🔑   Password");
        formField(form, g, row++, loginPassword);

        g.gridy = row++;
        g.insets = new Insets(20, 10, 4, 10);
        form.add(btnLogin, g);
        g.gridy = row++;
        g.insets = new Insets(4, 10, 4, 10);
        form.add(btnToRegister, g);
        g.gridy = row++;
        g.insets = new Insets(2, 10, 4, 10);
        form.add(btnForgotPassword, g);
        g.gridy = row;
        g.insets = new Insets(4, 10, 10, 10);
        form.add(loginStatus, g);

        JPanel card = centeredCard(form, "🚀  Welcome Back",
                "Login to access your Smart Converter dashboards");

        btnLogin.addActionListener(e -> doLogin());
        loginIdentity.addActionListener(e -> loginPassword.requestFocusInWindow());
        loginPassword.addActionListener(e -> doLogin());
        btnToRegister.addActionListener(e -> goTo(SCREEN_REGISTER));
        btnForgotPassword.addActionListener(e -> goTo(SCREEN_FORGOT));

        return card;
    }

    private JPanel buildForgotPasswordScreen() {
        forgotEmail = inputField("e.g.  john@email.com");
        forgotPassword = passwordField();
        forgotConfirm = passwordField();
        forgotStatus = statusLabel("Enter your email and new password to reset.");

        JButton btnReset = accentButton("Reset Password");
        JButton btnBackToLogin = linkButton("← Back to Login");

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(GUI.CARD);

        GridBagConstraints g = gbc();
        int row = 0;
        formLabel(form, g, row++, "  ✉   Email Address");
        formField(form, g, row++, forgotEmail);
        formLabel(form, g, row++, "  🔑   New Password");
        formField(form, g, row++, forgotPassword);
        formLabel(form, g, row++, "  🔑   Confirm Password");
        formField(form, g, row++, forgotConfirm);

        g.gridy = row++;
        g.insets = new Insets(20, 10, 4, 10);
        form.add(btnReset, g);
        g.gridy = row++;
        g.insets = new Insets(4, 10, 4, 10);
        form.add(btnBackToLogin, g);
        g.gridy = row;
        g.insets = new Insets(4, 10, 10, 10);
        form.add(forgotStatus, g);

        JPanel card = centeredCard(form, "🔐  Reset Your Password",
                "Enter your email and new password to regain access");

        btnReset.addActionListener(e -> doResetPassword());
        forgotPassword.addActionListener(e -> forgotConfirm.requestFocusInWindow());
        forgotConfirm.addActionListener(e -> doResetPassword());
        btnBackToLogin.addActionListener(e -> goToLoginAndClear());

        return card;
    }

    private JPanel buildSelectorScreen() {
        JPanel outer = new JPanel(new BorderLayout(0, 0));
        outer.setBackground(GUI.BG);
        outer.setBorder(BorderFactory.createEmptyBorder(36, 60, 28, 60));

        selectorTitle = new JLabel("Select a Converter", SwingConstants.CENTER);
        selectorTitle.setFont(GUI.F_TITLE);
        selectorTitle.setForeground(GUI.ACC);

        JLabel sub = new JLabel("Choose a category below to start converting", SwingConstants.CENTER);
        sub.setFont(GUI.F_SMALL);
        sub.setForeground(GUI.TSEC);
        sub.setBorder(BorderFactory.createEmptyBorder(6, 0, 28, 0));

        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(GUI.BG);
        hdr.add(selectorTitle, BorderLayout.CENTER);
        hdr.add(sub, BorderLayout.SOUTH);

        JPanel grid = new JPanel(new GridLayout(2, 4, 18, 18));
        grid.setBackground(GUI.BG);
        for (String key : converters.keySet()) {
            grid.add(converterCard(key));
        }

        selectorStatus = statusLabel("Tap any card to open the converter.");

        JButton logout = accentButton("⏏  Logout");
        logout.addActionListener(e -> doLogout());

        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setBackground(GUI.BG);
        bottom.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));
        bottom.add(selectorStatus, BorderLayout.CENTER);
        bottom.add(logout, BorderLayout.EAST);

        outer.add(hdr, BorderLayout.NORTH);
        outer.add(grid, BorderLayout.CENTER);
        outer.add(bottom, BorderLayout.SOUTH);
        return outer;
    }

    private JPanel converterCard(String name) {
        String ico = converterIcons.getOrDefault(name, "⚙");

        JLabel iconLbl = new JLabel(ico, SwingConstants.CENTER);
        iconLbl.setFont(new Font("Segoe UI", Font.BOLD, 34));
        iconLbl.setForeground(GUI.ACC);

        JLabel nameLbl = new JLabel(name, SwingConstants.CENTER);
        nameLbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        nameLbl.setForeground(GUI.TPRI);

        JLabel hint = new JLabel("Click to convert", SwingConstants.CENTER);
        hint.setFont(GUI.F_SMALL);
        hint.setForeground(GUI.TSEC);

        JPanel card = new JPanel(new GridLayout(3, 1, 0, 4));
        card.setBackground(GUI.CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GUI.BORD, 2, true),
                BorderFactory.createEmptyBorder(22, 16, 22, 16)));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.add(iconLbl);
        card.add(nameLbl);
        card.add(hint);

        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(0, 30, 50));
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(GUI.ACC, 2, true),
                        BorderFactory.createEmptyBorder(22, 16, 22, 16)));
                nameLbl.setForeground(GUI.ACC);
            }

            public void mouseExited(MouseEvent e) {
                card.setBackground(GUI.CARD);
                card.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(GUI.BORD, 2, true),
                        BorderFactory.createEmptyBorder(22, 16, 22, 16)));
                nameLbl.setForeground(GUI.TPRI);
            }

            public void mouseClicked(MouseEvent e) {
                openConverter(name);
            }
        });
        return card;
    }

    private JPanel buildConverterScreen() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(GUI.BG);

        converterCards = new CardLayout();
        converterHost = new JPanel(converterCards);
        converterHost.setBackground(GUI.BG);

        for (Map.Entry<String, Converter> e : converters.entrySet()) {
            converterHost.add(singleConverterPane(e.getKey(), e.getValue()), e.getKey());
        }

        outer.add(converterHost, BorderLayout.CENTER);
        return outer;
    }

    private JPanel singleConverterPane(String name, Converter c) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(GUI.BG);

        String ico = converterIcons.getOrDefault(name, "⚙");
        JLabel title = new JLabel("  " + ico + "   " + name + " Converter");
        title.setFont(GUI.F_TITLE);
        title.setForeground(GUI.ACC);
        title.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        JButton back = accentButton("← Back");
        JButton logout = accentButton("⏏ Logout");

        JPanel nav = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        nav.setBackground(new Color(4, 14, 28));
        nav.add(back);
        nav.add(logout);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(4, 14, 28));
        bar.setBorder(new MatteBorder(0, 0, 2, 0, GUI.BORD));
        bar.add(title, BorderLayout.WEST);
        bar.add(nav, BorderLayout.EAST);

        back.addActionListener(e -> cards.show(rootPanel, SCREEN_SELECTOR));
        logout.addActionListener(e -> doLogout());

        panel.add(bar, BorderLayout.NORTH);
        panel.add(c.createPanel(), BorderLayout.CENTER);
        return panel;
    }

    private void doRegister() {
        String username = regUsername.getText().trim();
        String email = regEmail.getText().trim();
        String mobile = regMobile.getText().trim();
        String password = new String(regPassword.getPassword()).trim();

        if (username.isEmpty()) {
            setStatus(regStatus, "⚠  Username is required.", GUI.ERR);
            return;
        }
        if (email.isEmpty()) {
            setStatus(regStatus, "⚠  Email is required.", GUI.ERR);
            return;
        }
        if (!email.contains("@") || email.indexOf('.', email.indexOf('@')) < 0) {
            setStatus(regStatus, "⚠  Enter a valid email (e.g. user@mail.com).", GUI.ERR);
            return;
        }
        if (mobile.isEmpty()) {
            setStatus(regStatus, "⚠  Mobile number is required.", GUI.ERR);
            return;
        }
        if (!mobile.replaceAll("[+\\-\\s]", "").matches("[0-9]{7,15}")) {
            setStatus(regStatus, "⚠  Mobile must contain 7–15 digits.", GUI.ERR);
            return;
        }
        if (password.isEmpty()) {
            setStatus(regStatus, "⚠  Password is required.", GUI.ERR);
            return;
        }
        if (password.length() < 4) {
            setStatus(regStatus, "⚠  Password must be at least 4 characters.", GUI.ERR);
            return;
        }

        try {
            UserAuth.register(username, password, email, mobile);
            setStatus(regStatus, "✅  Account created! Redirecting to login...", GUI.GREEN);
            clearLoginFields();
            Timer t = new Timer(1400, e -> goTo(SCREEN_LOGIN));
            t.setRepeats(false);
            t.start();
        } catch (IllegalArgumentException ex) {
            setStatus(regStatus, "⚠  " + ex.getMessage(), GUI.ERR);
        } catch (Exception ex) {
            setStatus(regStatus, "⚠  Error: " + ex.getMessage(), GUI.ERR);
        }
    }

    private void doLogin() {
        String identity = loginIdentity.getText().trim();
        String password = new String(loginPassword.getPassword()).trim();

        if (identity.isEmpty() || password.isEmpty()) {
            setStatus(loginStatus, "⚠  Please fill in both fields.", GUI.ERR);
            return;
        }

        try {
            String user = UserAuth.login(identity, password);
            if (user != null) {
                activeUser = user;
                setStatus(loginStatus, "✅  Login successful! Welcome, " + activeUser + "!", GUI.GREEN);
                selectorTitle.setText("👋  Welcome, " + activeUser + " — Choose a Converter");
                frame.setTitle("Advance Multi-Utility Converter System — " + activeUser);
                Timer t = new Timer(900, e -> goTo(SCREEN_SELECTOR));
                t.setRepeats(false);
                t.start();
            } else {
                setStatus(loginStatus, "⚠  Incorrect username/email/mobile or password.", GUI.ERR);
                clearPasswordField(loginPassword);
                loginPassword.requestFocusInWindow();
            }
        } catch (Exception ex) {
            setStatus(loginStatus, "⚠  Login error: " + ex.getMessage(), GUI.ERR);
        }
    }

    private void doResetPassword() {
        String email = forgotEmail.getText().trim();
        String password = new String(forgotPassword.getPassword()).trim();
        String confirm = new String(forgotConfirm.getPassword()).trim();

        if (email.isEmpty()) {
            setStatus(forgotStatus, "⚠  Email is required.", GUI.ERR);
            return;
        }
        if (!email.contains("@") || email.indexOf('.', email.indexOf('@')) < 0) {
            setStatus(forgotStatus, "⚠  Enter a valid email (e.g. user@mail.com).", GUI.ERR);
            return;
        }
        if (password.isEmpty()) {
            setStatus(forgotStatus, "⚠  New password is required.", GUI.ERR);
            return;
        }
        if (password.length() < 4) {
            setStatus(forgotStatus, "⚠  Password must be at least 4 characters.", GUI.ERR);
            return;
        }
        if (!password.equals(confirm)) {
            setStatus(forgotStatus, "⚠  Passwords do not match.", GUI.ERR);
            clearPasswordField(forgotConfirm);
            forgotConfirm.requestFocusInWindow();
            return;
        }

        try {
            UserAuth.resetPassword(email, password);
            setStatus(forgotStatus, "✅  Password reset successful! Redirecting to login...", GUI.GREEN);
            Timer t = new Timer(1400, e -> goToLoginAndClear());
            t.setRepeats(false);
            t.start();
        } catch (IllegalArgumentException ex) {
            setStatus(forgotStatus, "⚠  " + ex.getMessage(), GUI.ERR);
            clearPasswordField(forgotPassword);
            clearPasswordField(forgotConfirm);
            forgotEmail.requestFocusInWindow();
        } catch (Exception ex) {
            setStatus(forgotStatus, "⚠  Error: " + ex.getMessage(), GUI.ERR);
        }
    }

    private void openConverter(String name) {
        if (!converters.containsKey(name)) {
            setStatus(selectorStatus, "⚠  Converter not found: " + name, GUI.ERR);
            return;
        }
        converterCards.show(converterHost, name);
        cards.show(rootPanel, SCREEN_CONVERTER);
    }

    private void doLogout() {
        activeUser = null;
        clearRegisterFields();
        clearLoginFields();
        selectorTitle.setText("Select a Converter");
        setStatus(selectorStatus, "Logged out successfully.", GUI.TSEC);
        goTo(SCREEN_LOGIN);
    }

    private void goTo(String screen) {
        cards.show(rootPanel, screen);
    }

    private void goToLoginAndClear() {
        clearForgotPasswordFields();
        goTo(SCREEN_LOGIN);
    }

    private JPanel centeredCard(JPanel form, String title, String subtitle) {
        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(GUI.F_TITLE);
        titleLbl.setForeground(GUI.ACC);

        JLabel subLbl = new JLabel(subtitle, SwingConstants.CENTER);
        subLbl.setFont(GUI.F_SMALL);
        subLbl.setForeground(GUI.TSEC);
        subLbl.setBorder(BorderFactory.createEmptyBorder(6, 0, 22, 0));

        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(GUI.CARD);
        hdr.setBorder(BorderFactory.createEmptyBorder(36, 40, 0, 40));
        hdr.add(titleLbl, BorderLayout.CENTER);
        hdr.add(subLbl, BorderLayout.SOUTH);

        form.setBorder(BorderFactory.createEmptyBorder(0, 40, 36, 40));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(GUI.CARD);
        card.setBorder(new LineBorder(GUI.BORD, 2, true));
        card.add(hdr, BorderLayout.NORTH);
        card.add(form, BorderLayout.CENTER);

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(GUI.BG);
        outer.add(card, new GridBagConstraints());
        return outer;
    }

    private GridBagConstraints gbc() {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = 0;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;
        g.insets = new Insets(3, 10, 3, 10);
        return g;
    }

    private void formLabel(JPanel p, GridBagConstraints g, int row, String text) {
        g.gridy = row;
        g.insets = new Insets(10, 10, 2, 10);
        JLabel l = new JLabel(text);
        l.setFont(GUI.F_SMALL);
        l.setForeground(GUI.TSEC);
        p.add(l, g);
    }

    private void formField(JPanel p, GridBagConstraints g, int row, JComponent field) {
        g.gridy = row;
        g.insets = new Insets(2, 10, 2, 10);
        p.add(field, g);
    }

    private JTextField inputField(String tooltip) {
        JTextField f = new JTextField(28);
        f.setFont(GUI.F_BODY);
        f.setBackground(GUI.IBKG);
        f.setForeground(GUI.TPRI);
        f.setCaretColor(GUI.ACC);
        f.setToolTipText(tooltip);
        f.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GUI.BORD, 2),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        return f;
    }

    private JPasswordField passwordField() {
        JPasswordField f = new JPasswordField(28);
        f.setFont(GUI.F_BODY);
        f.setBackground(GUI.IBKG);
        f.setForeground(GUI.TPRI);
        f.setCaretColor(GUI.ACC);
        f.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GUI.BORD, 2),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        return f;
    }

    private JLabel statusLabel(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(GUI.F_SMALL);
        l.setForeground(GUI.TSEC);
        return l;
    }

    private JButton accentButton(String label) {
        JButton b = new JButton(label);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(GUI.ACC);
        b.setForeground(new Color(2, 7, 16));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createEmptyBorder(12, 26, 12, 26));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(GUI.GREEN);
            }

            public void mouseExited(MouseEvent e) {
                b.setBackground(GUI.ACC);
            }
        });
        return b;
    }

    private JButton linkButton(String label) {
        JButton b = new JButton(label);
        b.setFont(GUI.F_SMALL);
        b.setForeground(GUI.ACC);
        b.setContentAreaFilled(false);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));
        return b;
    }

    private void setStatus(JLabel lbl, String text, Color color) {
        lbl.setText(text);
        lbl.setForeground(color);
    }

    private void clearPasswordField(JPasswordField f) {
        f.setText("");
    }

    private void clearRegisterFields() {
        regUsername.setText("");
        regEmail.setText("");
        regMobile.setText("");
        clearPasswordField(regPassword);
        setStatus(regStatus, "Please fill in all fields to create your account.", GUI.TSEC);
    }

    private void clearLoginFields() {
        loginIdentity.setText("");
        clearPasswordField(loginPassword);
        setStatus(loginStatus, "Enter your credentials to continue.", GUI.TSEC);
    }

    private void clearForgotPasswordFields() {
        forgotEmail.setText("");
        clearPasswordField(forgotPassword);
        clearPasswordField(forgotConfirm);
        setStatus(forgotStatus, "Enter your email and new password to reset.", GUI.TSEC);
    }
}
