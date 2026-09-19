import javax.swing.*;
import java.awt.*;

public class LoginForm<JLabel, JTextField> extends JFrame{


    private final JTextField name;
    private final JTextField surname;
    private final JTextField email;
    private JPasswordField password;
    
    private final JButton login;


    public LoginForm(JTextField name, JTextField surname, JPasswordField, JButton login) {
        this.name = name;
        this.surname = surname;
        this.password = password;
        this.login = login;
        email = null;
    }


}
