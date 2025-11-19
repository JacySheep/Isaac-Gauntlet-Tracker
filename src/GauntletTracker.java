import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;

public class GauntletTracker extends JFrame{
    JPanel characterPanel, mainPanel;
    JButton testButton;
    JCheckBox[] characterCheckBoxes;
    int streak = 0;
    final String[] characterNames = {"Isaac", "Magdalene", "Cain", "Judas", "???", "Eve", "Samson", "Azazel", "Lazarus", 
                                "Eden", "The Lost", "Lilith", "Keeper", "Apollyon", "The Forgotten", "Bethany", 
                                "Jacob and Esau", "Tainted Isaac", "Tainted Magdalene", "Tainted Cain", "Tainted Judas", 
                                "Tainted ???", "Tainted Eve", "Tainted Samson", "Tainted Azazel", "Tainted Lazarus", "Tainted Eden", 
                                "Tainted The Lost", "Tainted Lilith", "Tainted Keeper", "Tainted Apollyon", "Tainted The Forgotten", 
                                "Tainted Bethany", "Tainted Jacob"};
    public GauntletTracker()
    {
        // Boilerplate code
        super("Isaac Gauntlet Tracker");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1280, 720);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        mainPanel = new JPanel(new BorderLayout()); 
        characterPanel = new JPanel(new GridLayout(17, 2));
        characterCheckBoxes = new JCheckBox[34];
        for(int i = 0; i < characterNames.length/2; i++) // Add all character checkboxes
        {
            // Adding both regular and tainted version at once because border layout is weird when it comes to the ordering
            characterCheckBoxes[i] = new JCheckBox(characterNames[i], true);
            characterPanel.add(characterCheckBoxes[i]);
            characterCheckBoxes[i + characterNames.length/2] = new JCheckBox(characterNames[i + characterNames.length/2], true);
            characterPanel.add(characterCheckBoxes[i + characterNames.length/2]);
        }
        
        testButton = new JButton("Generate");
        testButton.setActionCommand("generate");

        ActionListener buttonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getActionCommand().equals("generate"))
                {
                    boolean canGen = false;
                    for(JCheckBox c : characterCheckBoxes)
                    {
                        if(c.isSelected())
                        {
                            canGen = true;
                            break;
                        } 
                    }

                    if(canGen) // Only generate a new character if any checkboxes are selected
                    {
                        Random rand = new Random();
                        int randNum = 0;
                        do // Generate random number until it is valid
                        {
                            randNum = rand.nextInt(0, characterCheckBoxes.length);
                            if(characterCheckBoxes[randNum].isSelected()) break;
                        } while(true);

                        characterCheckBoxes[randNum].setSelected(false);
                        streak++;
                        JOptionPane.showMessageDialog(null, characterNames[randNum] + " " + streak);
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null, "No more characters left " + streak);
                    }
                }
            }
        };
        testButton.addActionListener(buttonListener);

        mainPanel.add(characterPanel, BorderLayout.CENTER);
        mainPanel.add(testButton, BorderLayout.PAGE_END);
        this.add(mainPanel);

        this.setVisible(true);
    }
}
