import javax.swing.*;
import java.awt.*;

public class RecursiveListerFrame extends JFrame
{
    JPanel mainPnl, titlePnl, displayPnl, buttonPnl;
    JLabel titleLbl, outputLbl;
    JTextArea displayTA;
    JScrollPane displaySP;
    JButton startBtn, quitBtn;

    public RecursiveListerFrame()
    {
        // Create main panel
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());

        // Build sub-panels
        //buildTitlePanel();
        mainPnl.add(titlePnl, BorderLayout.NORTH);
        //buildDisplayPanel();
        mainPnl.add(displayPnl, BorderLayout.CENTER);
        //buildButtonPanel();
        mainPnl.add(buttonPnl, BorderLayout.SOUTH);

        // Finalize main panel
        add(mainPnl);
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        setSize((screenSize.width / 4) * 3, (screenSize.height / 4) * 3);
        setLocation(screenSize.width / 8, screenSize.height / 8);
        setTitle("File Lister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void buildTitlePanel()
    {

    }

    private void buildDisplayPanel()
    {

    }

    private void buildButtonPanel()
    {
        
    }
}
