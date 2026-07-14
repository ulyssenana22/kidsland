package gui;

import model.RideOption;
import util.MoneyUtils;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.util.function.Consumer;

public class RideCardPanel extends JPanel {
    public RideCardPanel(RideOption option, Consumer<RideOption> onBook) {
        setLayout(new BorderLayout(8, 8));
        setBackground(Theme.CARD);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel imageLabel = new JLabel("", JLabel.CENTER);
        imageLabel.setPreferredSize(new Dimension(260, 125));

        try {
            File imageFile = new File("kidsland/images/" + option.getRide().getImagePath());
            System.out.println("Image searched at: " + imageFile.getAbsolutePath());
            System.out.println("Image exists: " + imageFile.exists());
            if (imageFile.exists()) {
                ImageIcon icon = new ImageIcon(imageFile.getAbsolutePath());
                Image scaled = icon.getImage().getScaledInstance(260, 125, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaled));
            } else {
                imageLabel.setText("[Ride image]");
            }
        } catch (Exception e) {
            imageLabel.setText("[Ride image]");
        }

        add(imageLabel, BorderLayout.NORTH);

        JPanel info = new JPanel(new GridLayout(0, 1, 3, 3));
        info.setBackground(Theme.CARD);

        JLabel name = new JLabel(option.getRide().getName());
        name.setFont(Theme.SUBTITLE);
        name.setForeground(Theme.BLUE);

        info.add(name);
        info.add(new JLabel("Type: " + option.getRide().getType()));
        info.add(new JLabel("Min height: " + option.getRide().getMinHeightCm() + " cm"));
        info.add(new JLabel("Capacity: " + option.getRide().getMaxCapacity()));
        info.add(new JLabel("Duration: " + option.getRide().getDurationMinutes() + " min"));
        info.add(new JLabel("Price: " + MoneyUtils.format(option.getRide().getBasePrice())));
        info.add(new JLabel("Date: " + option.getAvailableDate() + " | Time: " + option.getTimeSlot()));
        info.add(new JLabel("Available spots: " + option.getAvailableSpots()));

        add(info, BorderLayout.CENTER);

        JButton bookButton = new JButton("Add to Cart");
        bookButton.addActionListener(e -> onBook.accept(option));
        add(bookButton, BorderLayout.SOUTH);
    }
}
