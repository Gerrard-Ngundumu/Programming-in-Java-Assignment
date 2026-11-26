import java.applet.Applet;
import java.awt.Graphics;

public class BankApplet extends Applet {

    private String accountHolder;

    // Called when the applet is initialized
    public void init() {
        accountHolder = getParameter("accountHolder");

        if (accountHolder == null) {
            accountHolder = "Customer";
        }
    }

    // Called when the applet starts
    public void start() {
        System.out.println("Applet Started");
    }

    // Called when the applet stops
    public void stop() {
        System.out.println("Applet Stopped");
    }

    // Called when the applet is destroyed
    public void destroy() {
        System.out.println("Applet Destroyed");
    }

    // Displays content on the applet
    public void paint(Graphics g) {
        g.drawString("Welcome to the Bank Account System!", 30, 40);
        g.drawString("Account Holder: " + accountHolder, 30, 70);
    }
}