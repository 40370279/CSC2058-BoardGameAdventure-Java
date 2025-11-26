package DemoPackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;


public class OptionsMenu extends JFrame {
	private JCheckBox musicCheckBox;
    private JCheckBox soundEffectsCheckBox;
    private JCheckBox closeAutomaticallyCheckBox;
    
    	public OptionsMenu() { 
    		setTitle("Options Menu");
    		setSize(300, 200); 
    		setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
            
            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            
            musicCheckBox = new JCheckBox("Music");
            soundEffectsCheckBox = new JCheckBox("Sound Effects");
            closeAutomaticallyCheckBox = new JCheckBox("Close Automatically when game ends");
            
         // Add ItemListeners to checkboxes
            musicCheckBox.addItemListener(new ItemChangeListener());
            soundEffectsCheckBox.addItemListener(new ItemChangeListener());
            closeAutomaticallyCheckBox.addItemListener(new ItemChangeListener());

            panel.add(musicCheckBox);
            panel.add(soundEffectsCheckBox);
            panel.add(closeAutomaticallyCheckBox);

            add(panel);
        }
    	
    	class ItemChangeListener implements ItemListener {
            @Override
            public void itemStateChanged(ItemEvent e) {
                Object source = e.getItemSelectable();

                if (source == musicCheckBox) {
                    System.out.println("Music: " + (e.getStateChange() == ItemEvent.SELECTED));
                } else if (source == soundEffectsCheckBox) {
                    System.out.println("Sound Effects: " + (e.getStateChange() == ItemEvent.SELECTED));
                } else if (source == closeAutomaticallyCheckBox) {
                    System.out.println("Close Automatically when game ends: " + (e.getStateChange() == ItemEvent.SELECTED));
                }
            }
        }
    	
    	
    	public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                OptionsMenu frame = new OptionsMenu();
                frame.setVisible(true);
            });
        }
    }

