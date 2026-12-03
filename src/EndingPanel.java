import java.awt.*;
import javax.swing.*;

class EndingPanel extends JPanel {
    EndingPanel(GameFrame game) {
        setLayout(new GridBagLayout());
        setBackground(new Color(16,29,39));
        JPanel card=new JPanel();
        card.setBackground(new Color(31,48,59));
        card.setBorder(BorderFactory.createEmptyBorder(38,55,38,55));
        card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
        JLabel kicker=new JLabel("BITS PILANI • DUBAI CAMPUS");
        kicker.setForeground(new Color(201,211,216));
        kicker.setFont(new Font("SansSerif",Font.BOLD,15));
        kicker.setAlignmentX(CENTER_ALIGNMENT);
        JLabel title=new JLabel("ROOM ESCAPED!");
        title.setForeground(new Color(247,225,163));
        title.setFont(new Font("Serif",Font.BOLD,42));
        title.setAlignmentX(CENTER_ALIGNMENT);
        JLabel subtitle=new JLabel("You cracked all three puzzles.");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("SansSerif",Font.PLAIN,20));
        subtitle.setAlignmentX(CENTER_ALIGNMENT);
        JLabel detail=new JLabel("The campus doors are open. You made it out of BPDC.");
        detail.setForeground(new Color(211,221,224));
        detail.setFont(new Font("SansSerif",Font.PLAIN,15));
        detail.setAlignmentX(CENTER_ALIGNMENT);
        JButton again=new JButton("PLAY AGAIN");
        again.setAlignmentX(CENTER_ALIGNMENT);
        again.addActionListener(e -> game.showTitle());
        card.add(kicker);card.add(Box.createVerticalStrut(18));
        card.add(title);card.add(Box.createVerticalStrut(14));
        card.add(subtitle);card.add(Box.createVerticalStrut(10));
        card.add(detail);card.add(Box.createVerticalStrut(28));card.add(again);
        add(card);
    }
}
