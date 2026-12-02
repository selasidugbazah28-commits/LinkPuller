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
    private int WIDTH = 800;
    private int HEIGHT = 700;


    public static void main(String[] args) {
        HtmlRead app = new HtmlRead();
        // Declare object
        app.showEventDemo();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Java SWING Examples");
        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setLayout(new GridLayout(3, 1)); // makes boxes in the frame that are the exact same dimensions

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
        ta.setBounds(50, 5, WIDTH - 100, HEIGHT - 50);
        mainFrame.add(mb);  //add menu bar
        mainFrame.add(ta);//add typing area
        mainFrame.setJMenuBar(mb); //set menu bar

        statusLabel = new JLabel("", JLabel.CENTER); //after you click a button, an untypeable set of letters show up
        statusLabel.setSize(350, 100);

        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
        controlPanel = new JPanel();
        controlPanel.setLayout(new BorderLayout()); //set the layout of the pannel

        mainFrame.add(controlPanel);
        mainFrame.add(statusLabel);
        mainFrame.setVisible(true); // makes boxes in the frame that are the exact same dimensions
    }

    public HtmlRead() {

        String runAgain = "Yes"; // Makes it so you could rerun the program without rehitting the play button
        Scanner input = new Scanner(System.in); // Allows for text based reading from the console
        while (runAgain.equalsIgnoreCase("Yes")) {
            prepareGUI();
            try {


                System.out.println("Please enter a link (Add the entirety of it): "); // put your own link
                String website = input.nextLine(); // paste here

                System.out.println("You would like to see links that contain: "); // what keywords would you like to see?
                String filter2 = input.nextLine(); // input here


                System.out.println();
                //URL fred = new URL("https://open.spotify.com/"); // Where we look to pull links from (Spotify)
                URL bob = new URL(website); // Where we look to pull links from
                URLConnection urlc = bob.openConnection();
                urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(urlc.getInputStream()));
                String line;

                while ((line = reader.readLine()) != null) {
                    //  if (line.contains("milton")) {
                    //    System.out.println("where = " + line.indexOf(".edu"));
                    //   System.out.println(line);
                    // }


                    String[] pieces = line.split("href=\""); // Splits the line at href=" to print each link seperately
                    //line.replace("\'"," \"");
                    String filter = "Spotify"; // Filters for only links that contain spotify in them

                    for (int i = 1; i < pieces.length; i++) { // starts at 1 since 0 is just the text before the first link
                        int end = pieces[i].indexOf("\""); // finds the quote at the end of each link
                        String link = pieces[i].substring(0, end); // keeps only the text between the href and last quote
                        if (link.contains("")) {
                            //System.out.println(link); // This allows me to see every link in spotify
                        }
                        if (link.toLowerCase().contains(filter2.toLowerCase()) && link.contains("http") || link.contains("href=")) { // This makes the filter include lowercase and capital. Everything that contains milton and has http (No partial links) are printed out

                            System.out.println(link); // This prints out only links that contain spotify
                        }
                    }
                }
                reader.close();
            } catch (
                    Exception ex) { // This lets you know if there is something wrong with the link, catches run problems
                //System.out.println(ex);
                System.out.println("Poopy butt try again with a better link!" +
                        "");// Tells you to try again if a problem arises with the link ; very stinky extension from Mx. Bradford
            }
            System.out.println("Run Again? (Yes/No)"); // After all the links are pasted, ask if you would like to rerun the program with a possible different link
            runAgain = input.nextLine(); // input yes or no here to rerun the program or end it, anything but "Yes" or "yes" ends the program

        }


    }

    private void showEventDemo() {

        JButton okButton = new JButton("OK");
        JButton submitButton = new JButton("Submit");
        JButton cancelButton = new JButton("Cancel");

        okButton.setActionCommand("OK");
        submitButton.setActionCommand("Submit");
        cancelButton.setActionCommand("Cancel");

        okButton.addActionListener(new ButtonClickListener());
        submitButton.addActionListener(new ButtonClickListener());
        cancelButton.addActionListener(new ButtonClickListener());

        controlPanel.add(okButton, BorderLayout.WEST);
        controlPanel.add(submitButton, BorderLayout.CENTER);
        controlPanel.add(cancelButton, BorderLayout.EAST);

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

            if (command.equals("OK")) {
                statusLabel.setText("Ok Button clicked.");
            } else if (command.equals("Submit")) {
                statusLabel.setText("Submit Button clicked.");
            } else {
                statusLabel.setText("Cancel Button clicked.");
            }
        }
    }
}