import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;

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
        buildTitlePanel();
        mainPnl.add(titlePnl, BorderLayout.NORTH);
        buildDisplayPanel();
        mainPnl.add(displayPnl, BorderLayout.CENTER);
        buildButtonPanel();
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
        titlePnl = new JPanel();
        titleLbl = new JLabel("File Lister");
        titleLbl.setFont(new Font("Times New Roman", Font.BOLD, 72));
        titlePnl.add(titleLbl);
    }

    private void buildDisplayPanel()
    {
        // Panel
        displayPnl = new JPanel();
        displayPnl.setLayout(new BorderLayout());

        // Label
        outputLbl = new JLabel("Files Found:");
        outputLbl.setFont(new Font("Times New Roman", Font.PLAIN, 36));
        displayPnl.add(outputLbl, BorderLayout.NORTH);

        // Text Area & Scroll Pane
        displayTA = new JTextArea(20, 10);
        displayTA.setEditable(false);
        displayTA.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        displaySP = new JScrollPane(displayTA);
        displayPnl.add(displaySP);
    }

    private void buildButtonPanel()
    {
        // Panel
        buttonPnl = new JPanel();
        buttonPnl.setLayout(new GridLayout(1, 2));

        // Buttons //
        // Start Button
        startBtn = new JButton("Start");
        startBtn.setFont(new Font("Times New Roman", Font.BOLD, 36));
        startBtn.addActionListener((ActionEvent ae) ->
        {
            displayTA.setText("");
            for (File file : listFilesInDirectory(getDirectory()))
            {
                displayTA.append(file.getName() + "\n");
            }
        });
        buttonPnl.add(startBtn);

        // Quit Button
        quitBtn = new JButton("Quit");
        quitBtn.setFont(new Font("Times New Roman", Font.BOLD, 36));
        quitBtn.addActionListener((ActionEvent ae) ->
        {
            if (JOptionPane.showConfirmDialog(mainPnl, "Are you sure you want to quit?", "Quit?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
        });
        buttonPnl.add(quitBtn);
    }

    private File getDirectory()
    {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;

        File workingDirectory = new File(System.getProperty("user.dir"));
        chooser.setCurrentDirectory(workingDirectory);
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        while (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION)
        {
            JOptionPane.showMessageDialog(mainPnl, "No directory selected!", "ERROR: No Directory To List From!", JOptionPane.ERROR_MESSAGE);
        }

        selectedFile = chooser.getSelectedFile();

        return selectedFile;
    }

    private ArrayList<File> listFilesInDirectory(File directory)
    {
        ArrayList<File> files = new ArrayList<>();

        if (directory.isDirectory() && (directory.listFiles() != null))
        {
            for (File file : directory.listFiles())
            {
                files.addAll(listFilesInDirectory(file));
            }
        }
        else
        {
            files.add(directory);
        }

        return files;
    }
}
