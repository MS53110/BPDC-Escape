import java.awt.*;
import javax.imageio.ImageIO;
import javax.swing.*;

class TitlePanel extends JPanel {
    private final GameFrame game;
    private Image campus;
    TitlePanel(GameFrame game) {
        this.game = game;
        try { campus = ImageIO.read(TitlePanel.class.getResource("/campus-entrance.jpg")); }
        catch (Exception ignored) {}
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(950,600));
        JPanel overlay = new JPanel();
        overlay.setOpaque(false);
        overlay.setLayout(new BoxLayout(overlay, BoxLayout.Y_AXIS));
        overlay.setBorder(BorderFactory.createEmptyBorder(28,40,34,40));
        JLabel eyebrow = new JLabel("BITS PILANI • DUBAI CAMPUS");
        eyebrow.setForeground(Color.WHITE);
        eyebrow.setFont(new Font("SansSerif",Font.BOLD,16));
        eyebrow.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel heading = new JLabel("BPDC ESCAPE");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Serif",Font.BOLD,48));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextArea story = new JTextArea("You Have Been Locked Inside the BITS Campus.\nSolve These Puzzles, Uncover the Clues and Escape BPDC.");
        story.setWrapStyleWord(true); story.setLineWrap(true); story.setEditable(false);
        story.setOpaque(false); story.setForeground(Color.WHITE);
        story.setFont(new Font("SansSerif",Font.PLAIN,19));
        story.setMaximumSize(new Dimension(680,95));
        story.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton start = new JButton("START ESCAPE");
        start.setFont(new Font("SansSerif",Font.BOLD,18));
        start.setFocusPainted(false);
        start.setAlignmentX(Component.CENTER_ALIGNMENT);
        start.addActionListener(e -> game.startGame());
        overlay.add(Box.createVerticalGlue());
        overlay.add(eyebrow); overlay.add(Box.createVerticalStrut(10));
        overlay.add(heading); overlay.add(Box.createVerticalStrut(18));
        overlay.add(story); overlay.add(Box.createVerticalStrut(24));
        overlay.add(start); overlay.add(Box.createVerticalGlue());
        add(overlay,BorderLayout.CENTER);
    }
    protected void paintComponent(Graphics gg) {
        super.paintComponent(gg);
        Graphics2D g=(Graphics2D)gg.create();
        if(campus!=null) {
            int iw=campus.getWidth(this), ih=campus.getHeight(this);
            double scale=Math.max(getWidth()/(double)iw,getHeight()/(double)ih);
            int w=(int)(iw*scale), h=(int)(ih*scale);
            g.drawImage(campus,(getWidth()-w)/2,(getHeight()-h)/2,w,h,this);
        } else { g.setColor(new Color(20,35,48));g.fillRect(0,0,getWidth(),getHeight()); }
        g.setColor(new Color(0,0,0,155));g.fillRect(0,0,getWidth(),getHeight());
        g.dispose();
    }
}
