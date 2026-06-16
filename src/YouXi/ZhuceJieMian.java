package YouXi;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ZhuceJieMian extends JFrame implements MouseListener {

    private DengruJieMian loginFrame;

    JTextField usernameField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JPasswordField confirmPasswordField = new JPasswordField();

    JButton okButton = new JButton();
    JButton cancelButton = new JButton();

    public ZhuceJieMian(DengruJieMian loginFrame) {
        this.loginFrame = loginFrame;
        initFrame();
        initView();
        this.setVisible(true);
    }

    private void initFrame() {
        this.setSize(600, 680);
        this.setTitle("注册界面");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLayout(null);
        this.setAlwaysOnTop(true);
    }

    private void initView() {
        JLabel usernameText = new JLabel(new ImageIcon("image\\register\\注册用户名.png"));
        usernameText.setBounds(145, 242, 80, 30);
        this.getContentPane().add(usernameText);

        usernameField.setBounds(240, 245, 200, 30);
        this.getContentPane().add(usernameField);

        JLabel passLabel = new JLabel(new ImageIcon("image\\register\\注册密码.png"));
        passLabel.setBounds(145, 290, 70, 30);
        this.getContentPane().add(passLabel);

        passwordField.setBounds(240, 295, 200, 30);
        this.getContentPane().add(passwordField);

        JLabel confirmLabel = new JLabel(new ImageIcon("image\\register\\再次输入密码.png"));
        confirmLabel.setBounds(130, 343, 100, 30);
        this.getContentPane().add(confirmLabel);

        confirmPasswordField.setBounds(240, 345, 200, 30);
        this.getContentPane().add(confirmPasswordField);

        okButton.setBounds(150, 420, 128, 47);
        okButton.setIcon(new ImageIcon("image\\register\\注册按钮.png"));
        okButton.setBorderPainted(false);
        okButton.setContentAreaFilled(false);
        okButton.addMouseListener(this);
        this.getContentPane().add(okButton);

        cancelButton.setBounds(325, 420, 128, 47);
        cancelButton.setIcon(new ImageIcon("image\\register\\重置按钮.png"));
        cancelButton.setBorderPainted(false);
        cancelButton.setContentAreaFilled(false);
        cancelButton.addMouseListener(this);
        this.getContentPane().add(cancelButton);

        JLabel background = new JLabel(new ImageIcon("image\\register\\background.png"));
        background.setBounds(40, 40, 508, 580);
        this.getContentPane().add(background);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == okButton) {
            register();
        } else if (e.getSource() == cancelButton) {
            usernameField.setText("");
            passwordField.setText("");
            confirmPasswordField.setText("");
        }
    }

    private void register() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (username.length() == 0 || password.length() == 0 || confirmPassword.length() == 0) {
            showJDialog("所有字段都不能为空!");
            return;
        }

        if (!username.matches("^(?![0-9]+$)[a-zA-Z0-9]+$")) {
            showJDialog("用户名格式错误!\n要求:\n1.只能包含字母和数字\n2.不能为纯数字");
            return;
        }

        if (!password.matches("^[a-zA-Z0-9]+$")) {
            showJDialog("密码格式错误!\n要求:\n只能包含字母和数字");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showJDialog("两次输入的密码不一致!");
            return;
        }

        User newUser = new User(username, password);
        if (DengruJieMian.containsUser(newUser)) {
            showJDialog("用户名已存在!");
            return;
        }

        DengruJieMian.addUser(newUser);

        JOptionPane.showMessageDialog(this,
                "注册成功!\n\n用户名: " + username + "\n密码: " + password + "\n\n请使用新账号登录!",
                "✅ 注册成功",
                JOptionPane.INFORMATION_MESSAGE);

        System.out.println("新用户注册成功:");
        System.out.println("  用户名: " + username);
        System.out.println("  密码: " + password);
        System.out.println("  当前用户总数: " + DengruJieMian.allUsers.size());

        this.dispose();
        loginFrame.setVisible(true);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getSource() == okButton) {
            okButton.setIcon(new ImageIcon("image\\register\\注册按下.png"));
        } else if (e.getSource() == cancelButton) {
            cancelButton.setIcon(new ImageIcon("image\\register\\重置按下.png"));
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (e.getSource() == okButton) {
            okButton.setIcon(new ImageIcon("image\\register\\注册按钮.png"));
        } else if (e.getSource() == cancelButton) {
            cancelButton.setIcon(new ImageIcon("image\\register\\重置按钮.png"));
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private void showJDialog(String content) {
        JDialog jDialog = new JDialog();
        jDialog.setSize(250, 150);
        jDialog.setAlwaysOnTop(true);
        jDialog.setLocationRelativeTo(null);
        jDialog.setModal(true);

        JLabel warning = new JLabel(content);
        warning.setBounds(0, 0, 250, 150);
        jDialog.getContentPane().add(warning);

        jDialog.setVisible(true);
    }
}
