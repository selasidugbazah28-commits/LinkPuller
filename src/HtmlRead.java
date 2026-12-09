import java.net.*;
import java.io.*;
import java.util.Scanner;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class HtmlRead implements ActionListener {
    private JFrame mainFrame;
    private JLabel statusLabel;
    private JPanel controlPanel;
    private JMenuBar mb;
    private JMenu file, edit, help;
    private JMenuItem cut, copy, paste, selectAll;
    private JTextArea ta; //typing area
    private JTextField filterField;
    private JTextField urlField;
    private int WIDTH = 800;
    private int HEIGHT = 700;


    public static void main(String[] args) {
        HtmlRead app = new HtmlRead();
        // Declare object
        app.showEventDemo();
    }


    private void prepareGUI() {
        mainFrame = new JFrame("Link Puller ");
        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setLayout(new BorderLayout()); // makes boxes in the frame that are the exact same dimensions



        //menu at top
        cut = new JMenuItem("cut");
        copy = new JMenuItem("copy");
        paste = new JMenuItem("paste");
        selectAll = new JMenuItem("selectAll");
        cut.addActionListener(this);
        copy.addActionListener(this);
        paste.addActionListener(this);
        selectAll.addActionListener(this);

        mb = new JMenuBar();
        file = new JMenu("File");
        edit = new JMenu("Edit");
        help = new JMenu("Help");
        edit.add(cut);
        edit.add(copy);
        edit.add(paste);
        edit.add(selectAll);
        mb.add(file);
        mb.add(edit);
        mb.add(help);
        //end menu at top

        ta = new JTextArea(); //use it starting with a J, not without it
        mainFrame.add(mb);  //add menu bar
        mainFrame.add(ta);//add typing area
        mainFrame.setJMenuBar(mb); //set menu bar

        statusLabel = new JLabel("", JLabel.CENTER); //after you click a button, an untypeable set of letters show up
        statusLabel.setSize(350, 100);

        urlField =  new JTextField(40);
        filterField = new JTextField(12);

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
        controlPanel = new JPanel();

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Input: "));
        inputPanel.add(urlField);

        JPanel topPanel = new JPanel(new GridLayout(2,1));
        topPanel.add(inputPanel);
        topPanel.add(controlPanel);



        mainFrame.add(topPanel, BorderLayout.NORTH);
        mainFrame.add(new JScrollPane(ta),BorderLayout.CENTER);
        mainFrame.setVisible(true); // makes boxes in the frame that are the exact same dimensions
    }


    public HtmlRead() {
        prepareGUI();
    }
    private void readLinks(String filter2)
    {
        ta.setText("");

            try {


                URL bob = new URL(urlField.getText()); // Where we look to pull links from
                URLConnection urlc = bob.openConnection();
                urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(urlc.getInputStream()));
                String line;

                while ((line = reader.readLine()) != null) {


                    String[] pieces = line.split("href=\""); // Splits the line at href=" to print each link seperately


                    for (int i = 1; i < pieces.length; i++) { // starts at 1 since 0 is just the text before the first link
                        int end = pieces[i].indexOf("\""); // finds the quote at the end of each link
                        if (end ==-1 ){
                            continue;
                        }
                        String link = pieces[i].substring(0, end); // keeps only the text between the href and last quote
                        if (link.contains("")) {

                        }
                        if (link.toLowerCase().contains(filter2.toLowerCase()) && link.contains("http") || link.contains("href=")) { // This makes the filter include lowercase and capital. Everything that contains milton and has http (No partial links) are printed out

                            ta.append(link + "\n");
                        }
                    }
                }
                reader.close();
            } catch (
                    Exception ex) { // This lets you know if there is something wrong with the link, catches run problems

                ta.setText("Poopy butt try again with a better link!");
            }
        }



   // }

    private void showEventDemo() {

        JButton resetButton = new JButton("Reset");
        JButton submitButton = new JButton("Submit");
        JButton refineButton = new JButton("Refine");

        resetButton.setActionCommand("Reset");
        submitButton.setActionCommand("Submit");
        refineButton.setActionCommand("Refine");

        resetButton.addActionListener(new ButtonClickListener());
        submitButton.addActionListener(new ButtonClickListener());
        refineButton.addActionListener(new ButtonClickListener());

        controlPanel.add(refineButton);
        controlPanel.add(submitButton);
        controlPanel.add(filterField);
        controlPanel.add(resetButton);

        mainFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cut)
            ta.cut();
        if (e.getSource() == paste)
            ta.paste();
        if (e.getSource() == copy)
            ta.copy();
        if (e.getSource() == selectAll)
            ta.selectAll();
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.equals("Submit")) {
                readLinks("");
            } else if (command.equals("Refine")) {
                readLinks(filterField.getText());
            } else {
                urlField.setText("");
                filterField.setText("");
                ta.setText("");
            }
        }
    }
}
