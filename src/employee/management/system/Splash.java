package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {
    Splash() {
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        // scale kro acc to our frame
        Image i2 = i1.getImage().getScaledInstance(1170, 650, Image.SCALE_DEFAULT);
        // kyuki image i2 ko direct show ni kr sakte frame me, islie ImageIcon bana rahe
        ImageIcon i3 = new ImageIcon(i2);
        // ImageIcn direct frame me add nahi kar skate, islie Jlable image bana rhe
        JLabel image = new JLabel(i3);
        // image ko kaha rkhna h
        image.setBounds(0, 0, 1170, 650);
        add(image);

        setSize(1170, 650);
        setLocation(250, 150);
        setVisible(true);
        setLayout(null);
        try {
            Thread.sleep(5000);
            setVisible(false);
            new Login();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Splash();
    }
}