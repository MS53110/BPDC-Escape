import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class RoomPanel extends JPanel {
    protected final GameFrame game;
    private final Room room;
    protected GameObject hover;
    RoomPanel(GameFrame game, Room room) {
        this.game = game;
        this.room = room;
        setPreferredSize(new Dimension(950, 600));
        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseMoved(MouseEvent e) {
                hover = object(e);
                setCursor(Cursor.getPredefinedCursor(hover == null?Cursor.DEFAULT_CURSOR:Cursor.HAND_CURSOR));
                setToolTipText(hover == null?null:hover.getName());
                repaint();
            }
        });
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                GameObject o = object(e);
                if (o != null && !game.getGameState().won())o.interact(game);
            }
        });
    }
    private GameObject object(MouseEvent e) {
        return room.at(e.getX()*760/getWidth(), e.getY()*480/getHeight());
    }
    void color(Graphics2D g, String c) {
        g.setColor(Color.decode(c));
    }
    void r(Graphics2D g, int x, int y, int w, int h, String c) {
        color(g, c);
        g.fillRect(x, y, w, h);
    }
    void o(Graphics2D g, int x, int y, int w, int h, String c) {
        color(g, c);
        g.fillOval(x, y, w, h);
    }
    void p(Graphics2D g, String c, int... a) {
        Polygon p = new Polygon();
        for (int i = 0;
        i<a.length;
        i+=2)p.addPoint(a[i], a[i+1]);
        color(g, c);
        g.fillPolygon(p);
    }
    void t(Graphics2D g, String s, int x, int y, int n, String c) {
        color(g, c);
        g.setFont(new Font("SansSerif", Font.BOLD, n));
        g.drawString(s, x, y);
    }
    void chair(Graphics2D g, int x, int y, double s) {
        Graphics2D a = (Graphics2D)g.create();
        a.translate(x, y);
        a.scale(s, s);
        color(a, "#a8b1b5");
        a.setStroke(new BasicStroke(3));
        a.drawLine(-14, 0, -17, 30);
        a.drawLine(14, 0, 17, 30);
        a.drawLine(-10, 8, -8, 34);
        a.drawLine(10, 8, 8, 34);
        o(a, -19, -5, 38, 18, "#143e91");
        a.setPaint(new GradientPaint(-19, -28, new Color(40, 89, 181), 19, 0, new Color(12, 40, 103)));
        a.fillRoundRect(-19, -28, 38, 28, 10, 10);
        o(a, -5, -22, 10, 5, "#1c344b");
        a.dispose();
    }
    void table(Graphics2D g, int x, int y, double s) {
        Graphics2D a = (Graphics2D)g.create();
        a.translate(x, y);
        a.scale(s, s);
        r(a, -3, 0, 6, 40, "#7e8586");
        o(a, -20, 35, 40, 8, "#7e8586");
        a.setPaint(new GradientPaint(0, -17, new Color(250, 249, 242), 0, 17, new Color(203, 202, 194)));
        a.fillOval(-53, -17, 106, 34);
        a.setColor(new Color(166, 166, 159));
        a.setStroke(new BasicStroke(0.8f));
        a.drawOval(-53, -17, 106, 34);
        a.dispose();
    }
    // Repeating ornamental carpet, drawn in perspective with Java2D paths.
    private void carpet(Graphics2D g) {
        Graphics2D a = (Graphics2D)g.create();
        Polygon floor = new Polygon(new int[]{0, 119, 641, 760, 760, 0}, new int[]{370, 286, 286, 370, 480, 480}, 6);
        a.clip(floor);
        a.setPaint(new GradientPaint(0, 286, new Color(42, 39, 32), 0, 480, new Color(29, 28, 25)));
        a.fill(floor);
        for (double y = 289;
        y<510;
        ) {
            double depth = (y-280)/200.0;
            double scale = .28+depth*.85;
            double step = 47*scale;
            for (double x = 380-Math.ceil(390/step)*step;
            x<800;
            x+=step) {
                Graphics2D b = (Graphics2D)a.create();
                b.translate(x, y);
                b.scale(scale, scale*.58);
                ornament(b);
                b.dispose();
            }
            y+=27*scale;
        }
        a.dispose();
    }
    private void ornament(Graphics2D g) {
        g.setStroke(new BasicStroke(1.25f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(154, 128, 70));
        for (int i = 0;
        i<4;
        i++) {
            Graphics2D a = (Graphics2D)g.create();
            a.rotate(i*Math.PI/2);
            java.awt.geom.Path2D.Double vine = new java.awt.geom.Path2D.Double();
            vine.moveTo(0, 0);
            vine.curveTo(5, -12, 19, -18, 21, -8);
            vine.curveTo(24, 2, 9, 6, 10, -3);
            vine.curveTo(10, -8, 16, -8, 16, -4);
            a.draw(vine);
            java.awt.geom.Path2D.Double leaf = new java.awt.geom.Path2D.Double();
            leaf.moveTo(6, -9);
            leaf.quadTo(0, -20, 10, -21);
            leaf.quadTo(15, -13, 6, -9);
            a.fill(leaf);
            a.dispose();
        }
        g.setColor(new Color(194, 164, 94));
        for (int i = 0;
        i<6;
        i++) {
            double angle = i*Math.PI/3;
            g.fill(new java.awt.geom.Ellipse2D.Double(3*Math.cos(angle)-1.4, 3*Math.sin(angle)-1.4, 2.8, 2.8));
        }
        g.setColor(new Color(99, 83, 49));
        g.fillOval(-1, -1, 2, 2);
    }
    protected void paintComponent(Graphics gg) {
        super.paintComponent(gg);
        Graphics2D g = (Graphics2D)gg.create();
        g.scale(getWidth()/760.0, getHeight()/480.0);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        r(g, 0, 0, 760, 480, "#656d70");
        p(g, "#8b9293", 0, 0, 760, 0, 641, 117, 119, 117);
        color(g, "#5f686b");
        for (int y:new int[]{32, 68, 95})g.drawLine(0, y, 760, y);
        for (int x = 95;
        x<760;
        x+=150)g.drawLine(x, 0, 119+(x*522/760), 117);
        for (int x:new int[]{65, 315, 565})p(g, "#f7f1d4", x, 24, x+100, 24, x+110, 46, x+20, 46);
        r(g, 119, 117, 522, 169, "#c5bba5");
        p(g, "#c2b8a5", 0, 0, 119, 117, 119, 286, 0, 370);
        p(g, "#b6aa97", 760, 0, 641, 117, 641, 286, 760, 370);
        for (int x = 130;
        x<640;
        x+=55)for (int y = 128;
        y<245;
        y+=43) {
            r(g, x, y, 44, 33, "#b9af9c");
            r(g, x+2, y+2, 40, 29, "#c0b6a3");
        }
        carpet(g);
        r(g, 119, 249, 522, 37, "#292e30");
        p(g, "#292e30", 0, 325, 119, 249, 119, 286, 0, 370);
        p(g, "#292e30", 641, 249, 760, 325, 760, 370, 641, 286);
        p(g, "#b1a58b", 119, 273, 563, 273, 594, 302, 92, 302);
        r(g, 92, 302, 502, 14, "#665e50");
        r(g, 186, 128, 348, 119, "#171918");
        r(g, 190, 132, 340, 111, "#101716");
        t(g, "BITS PILANI", 300, 170, 20, "#e7e5dd");
        t(g, "DUBAI CAMPUS", 305, 190, 14, "#d6e0dd");
        t(g, "SEMINAR HALL  •  AV STANDBY", 267, 213, 10, "#8ca4ac");
        for (int x = 246;
        x<480;
        x+=82) {
            r(g, x, 256, 76, 24, "#dddcd0");
            r(g, x+4, 252, 68, 12, "#eee9db");
        }
        p(g, "#694334", 143, 222, 185, 222, 180, 289, 148, 289);
        r(g, 138, 218, 51, 9, "#382f2b");
        o(g, 154, 239, 20, 20, "#b6a36b");
        t(g, "BPDC", 151, 269, 9, "#eee1c5");
        r(g, 154, 213, 20, 5, "#e4d9b3");
        o(g, 577, 133, 36, 36, "#41494a");
        o(g, 580, 136, 30, 30, "#e6e4d6");
        color(g, "#292d30");
        g.setStroke(new BasicStroke(2));
        g.drawLine(595, 151, 588, 141);
        g.drawLine(595, 151, 607, 151);
        r(g, 560, 181, 71, 105, "#583a2d");
        r(g, 594, 182, 2, 103, "#291e19");
        r(g, 570, 195, 17, 26, "#263b40");
        r(g, 603, 195, 17, 26, "#263b40");
        r(g, 588, 239, 3, 14, "#b8b4a2");
        r(g, 600, 239, 3, 14, "#b8b4a2");
        r(g, 638, 226, 14, 23, "#27343a");
        o(g, 642, 229, 6, 6, game.getGameState().won()?"#82e1a0":"#d75d4f");
        for (int x = 130;
        x <= 540;
        x+=31)chair(g, x, 309, .48);
        for (int x = 155;
        x <= 535;
        x+=36)chair(g, x, 327, .58);
        for (int x = 220;
        x <= 520;
        x+=50)chair(g, x, 345, .65);
        for (int x = 245;
        x <= 485;
        x+=60)chair(g, x, 365, .85);
        table(g, 355, 387, .85);
        chair(g, 310, 414, .85);
        chair(g, 402, 414, .85);
        chair(g, 100, 377, 1);
        chair(g, 198, 387, 1);
        table(g, 148, 398, 1.2);
        if (!game.getGameState().has("Event note"))p(g, "#e7d5a0", 130, 388, 154, 384, 166, 397, 141, 402);
        chair(g, 95, 447, 1.15);
        chair(g, 210, 447, 1.15);
        chair(g, 530, 389, 1);
        chair(g, 638, 389, 1);
        table(g, 583, 411, 1.3);
        chair(g, 551, 454, 1.3);
        if (!game.getGameState().has("Access card"))r(g, 544, 452, 17, 10, "#d4c5a3");
        chair(g, 655, 452, 1.2);
        if (hover != null && !game.getGameState().won()) {
            r(g, 8, 8, 220, 26, "#17252b");
            t(g, "Inspect: "+hover.getName(), 15, 26, 13, "#f7e1a3");
        }
        if (game.getGameState().won()) {
            r(g, 200, 185, 360, 90, "#17252b");
            t(g, "YOU ESCAPED!", 270, 225, 28, "#f7e1a3");
            t(g, "Room 1 complete", 315, 250, 14, "#ffffff");
        }
        g.dispose();
    }
}
