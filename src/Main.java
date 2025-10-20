import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("GUI Assignment!");

        // creating labels
        JLabel label = new JLabel();

        // sets label text
        label.setText("Hello");
        label.setFont(new Font("Sans", Font.PLAIN,35));

        // set label positions
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        // set bounds
        label.setBounds(0,200,1000,600);

        // set background color
        label.setBackground(Color.GRAY);
        label.setOpaque(true);

        // create button for rolling d6
        JButton rollD6 = new JButton("Roll D6");
        rollD6.addActionListener(e -> {
            // rolls random number between 1 and 6
            int roll = (int) (Math.random() * 6) + 1;
            // sets text on frame to new text and number rolled
            label.setText("You rolled a " + roll);
        });

        // create button for rolling d10
        JButton rollD10 = new JButton("Roll D10");
        rollD10.addActionListener(e -> {
            int roll = (int) (Math.random() * 10) + 1;
            label.setText("You rolled a " + roll);
        });

        // create button for rolling d12
        JButton rollD12 = new JButton("Roll D12");
        rollD12.addActionListener(e -> {
            int roll = (int) (Math.random() * 12) + 1;
            label.setText("You rolled a " + roll);
        });

        // create button for rolling d20
        JButton rollD20 = new JButton("Roll D20");
        rollD20.addActionListener(e -> {
            int roll = (int) (Math.random() * 20) + 1;
            label.setText("You rolled a " + roll);
        });

        // frog button create frog icon
        JButton frogButton = new JButton("Frog");
        frogButton.addActionListener(e -> {
            ImageIcon froggy = new ImageIcon("src/froggy.png");
            // sets icon to froggy
            label.setIcon(froggy);
            // positions text in the center
            label.setHorizontalTextPosition(JLabel.CENTER);
            // positions text on top of image
            label.setVerticalTextPosition(JLabel.TOP);

        });

        // create cat icon
        JButton catButton = new JButton("Cat");
        catButton.addActionListener(e -> {
            ImageIcon cat = new ImageIcon("src/cat.png");
            label.setIcon(cat);
            label.setHorizontalTextPosition(JLabel.CENTER);
            label.setVerticalTextPosition(JLabel.TOP);
        });

        // creates new text field
        JTextField textField = new JTextField();
        // sets the dimensions of the text field
        textField.setPreferredSize(new Dimension(100,40));
        // sets the font style and size
        textField.setFont(new Font("Serif", Font.PLAIN,35));

        // button to convert to celsius
        JButton fahrenheitConversion = new JButton("Convert to Celsius");
        fahrenheitConversion.addActionListener(e -> {
            // take text from text field and parses to a double
            double i = Double.parseDouble(textField.getText());
            // equation to convert to celsius
            double c = (i - 32) * 5/9;
            // sets new text
            label.setText("The temperature in Celsius is " + c);
        });

        // button to convert to Fahrenheit
        JButton celsiusConversion = new JButton("Convert to Fahrenheit");
        celsiusConversion.addActionListener(e -> {
            // take text from text field and parses to a double
            double i = Double.parseDouble(textField.getText());
            // equation to convert to Fahrenheit
            double f = (i * 9/5) + 32;
            // sets new text
            label.setText("The temperature in Fahrenheit is " + f);
        });


        // create panel; set color and bounds
        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.BLUE);
        bluePanel.setBounds(0,0,1000,100);

        // create panel, sets color and bounds
        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(Color.GREEN);
        greenPanel.setBounds(0,100,1000,100);


        Frame frame = new Frame();

        bluePanel.add(Box.createHorizontalGlue());
        bluePanel.add(rollD6);
        bluePanel.add(rollD10);
        bluePanel.add(rollD12);
        bluePanel.add(rollD20);
        bluePanel.add(frogButton);
        bluePanel.add(catButton);
        bluePanel.add(Box.createHorizontalGlue());
        greenPanel.add(Box.createHorizontalGlue());
        greenPanel.add(textField);
        greenPanel.add(fahrenheitConversion);
        greenPanel.add(celsiusConversion);
        greenPanel.add(Box.createHorizontalGlue());
        frame.add(label);
        frame.add(greenPanel);
        frame.add(bluePanel);


    }
}