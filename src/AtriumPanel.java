import java.awt.*;
import java.awt.geom.*;
class AtriumPanel extends RoomPanel {
    private final Image crest=loadCrest();
    private Image loadCrest() {
        try {
            return javax.imageio.ImageIO.read(AtriumPanel.class.getResource("/bits-crest.png"));
        } catch(Exception e) {
            return null;
        }
    }
    AtriumPanel(GameFrame g) {
        super(g, new AtriumRoom());
    }
    void grad(Graphics2D g, int x, int y, int w, int h, String a, String b) {
        g.setPaint(new GradientPaint(x, y, Color.decode(a), x, y+h, Color.decode(b)));
        g.fillRect(x, y, w, h);
    }
    void line(Graphics2D g, String c, float w, int x, int y, int xx, int yy) {
        color(g, c);
        g.setStroke(new BasicStroke(w));
        g.drawLine(x, y, xx, yy);
    }
    void banner(Graphics2D g, int x, String c, String label, int type) {
        p(g, c, x, 40, x+56, 40, x+55, 131, x+28, 148, x+1, 131);
        line(g, "#e4d9b7", 2, x-4, 39, x+60, 39);
        for(int i=0;i<4;i++)for(int j=0;j<3;j++) {
            int a=x+10+j*17, b=52+i*16;
            color(g, "#f5e9cf");
            g.setStroke(new BasicStroke(1));
            if(type==0) {
                g.drawOval(a-4, b-5, 8, 9);
                g.drawLine(a-2, b+5, a+2, b+5);
            } else if(type==1) {
                g.drawArc(a-5, b-5, 10, 9, 180, 180);
                g.drawLine(a, b+4, a, b+7);
                g.drawLine(a-3, b+7, a+3, b+7);
            } else {
                p(g, "#f5e9cf", a-6, b, a-1, b-1, a+3, b-6, a+2, b, a+7, b+2, a+1, b+3, a-2, b+7, a-2, b+2);
            }
        }
        t(g, label, x+4, 128, 11, "#ffffff");
    }
    void diamond(Graphics2D g, int x, int y, boolean award) {
        Graphics2D a=(Graphics2D)g.create();
        a.translate(x, y);
        a.rotate(Math.PI/4);
        for(int i=8;i>0;i--) {
            a.setColor(new Color(180, 241, 255, 12));
            a.fillRoundRect(-23-i, -23-i, 46+2*i, 46+2*i, 10, 10);
        }
        a.setColor(Color.decode(award?"#e5f4f6":"#918d85"));
        a.fillRoundRect(-23, -23, 46, 46, 9, 9);
        a.dispose();
        if(award) {
            o(g, x-8, y-14, 16, 16, "#aebfc4");
            p(g, "#d1a54d", x-12, y+5, x+12, y+5, x, y+17);
        }
    }
    void plant(Graphics2D g, int x, int y) {
        o(g, x-14, y-5, 28, 9, "#77766b");
        r(g, x-9, y-20, 18, 22, "#242b2a");
        o(g, x-9, y-24, 18, 8, "#3a4039");
        for(int i=0;i<7;i++) {
            int xx=x+(i-3)*5;
            line(g, "#526448", 1, x, y-20, xx, y-47+Math.abs(i-3)*4);
            o(g, xx-5, y-48+Math.abs(i-3)*4, 10, 13, i%2==0?"#496746":"#69815a");
        }
    }
    // Curved modular upholstery: annular segments in a shallow perspective projection.
    void segment(Graphics2D g, int cx, int cy, double rx, double ry, double inner, int start, int sweep, int depth, String c) {
        Area top=new Area(new Arc2D.Double(-rx, -ry, 2*rx, 2*ry, start, sweep, Arc2D.PIE));
        top.subtract(new Area(new Ellipse2D.Double(-rx*inner, -ry*inner, 2*rx*inner, 2*ry*inner)));
        Graphics2D a=(Graphics2D)g.create();
        a.translate(cx, cy);
        for(int d=depth;d>=0;d--) {
            a.translate(0, d);
            a.setColor(Color.decode(c).darker());
            a.fill(top);
            a.translate(0, -d);
        }
        a.setPaint(new GradientPaint(0, (float)-ry, Color.decode(c).brighter(), 0, (float)ry, Color.decode(c)));
        a.fill(top);
        a.dispose();
    }
    void lounge(Graphics2D g, int x, int y, int w, String c, String accent) {
        double rx=w/2.0, ry=w*.19;
        o(g, x-w/2-3, y+8, w+6, (int)(ry*2+18), "#aaa69c");
        for(int start:new int[] {
            15, 135, 255
        }
        ) {
            segment(g, x, y, rx, ry, .37, start, 102, 18, "#d9d6cd");
            segment(g, x, y-13, rx, ry, .72, start, 102, 14, c);
        }
        segment(g, x, y-2, rx*.32, ry*.48, 0, 0, 180, 12, accent);
        segment(g, x, y-2, rx*.32, ry*.48, 0, 180, 180, 12, c);
    }
    protected void paintComponent(Graphics gg) {
        Graphics2D g=(Graphics2D)gg.create();
        g.scale(getWidth()/760.0, getHeight()/480.0);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        grad(g, 0, 0, 760, 480, "#d8d6cd", "#a9aaa3");
        // Upper atrium and suspended ceiling.
        grad(g, 0, 0, 760, 159, "#858982", "#525c5b");
        for(int y=12;y<130;y+=22)line(g, "#777c75", 1, 0, y, 760, y);
        for(int x=-100;x<900;x+=65)line(g, "#777c75", 1, x, 0, 380+(x-380)*2/3, 140);
        for(int x=95;x<760;x+=145)o(g, x, 18, 13, 6, "#fff9df");
        // White balcony railings follow a shallow curve.
        for(int x=0;x<760;x+=13) {
            int y=80+(int)(34*Math.sin(Math.PI*x/760));
            line(g, "#e9e7de", 2, x, y, x, y+45);
        }
        for(int x=0;x<760;x+=5) {
            int y=80+(int)(34*Math.sin(Math.PI*x/760)), yy=80+(int)(34*Math.sin(Math.PI*(x+5)/760));
            line(g, "#f3f0e7", 2, x, y, x+5, yy);
            line(g, "#e9e7de", 2, x, y+44, x+5, yy+44);
        }
        Path2D fascia=new Path2D.Double();
        fascia.moveTo(0, 125);
        fascia.quadTo(380, 202, 760, 125);
        fascia.lineTo(760, 222);
        fascia.quadTo(380, 270, 0, 222);
        fascia.closePath();
        g.setPaint(new GradientPaint(0, 130, Color.decode("#f3f1e9"), 0, 245, Color.decode("#d7d7cd")));
        g.fill(fascia);
        banner(g, 290, "#d9a416", "innovate", 0);
        banner(g, 352, "#699cc3", "achieve", 1);
        banner(g, 414, "#b62438", "lead", 2);
        // Center the complete campus name independently of the crest.
        String name="BITS Pilani, Dubai Campus";
        int size=32;
        do {
            g.setFont(new Font("Serif", Font.BOLD, size--));
        }
        while(g.getFontMetrics().stringWidth(name)>590);
        int tw=g.getFontMetrics().stringWidth(name), tx=(760-tw)/2;
        if(crest!=null)g.drawImage(crest, Math.max(5, tx-60), 169, 54, 54, null);
        for(int dx=-2;dx<=2;dx++)for(int dy=-2;dy<=2;dy++) {
            color(g, "#e5f7ff");
            g.drawString(name, tx+dx, 207+dy);
        }
        color(g, "#152b50");
        g.drawString(name, tx, 207);
        // Ground floor, recessed corridors and light timber flooring.
        grad(g, 0, 239, 760, 121, "#bfc4bf", "#e4e3da");
        p(g, "#a8b0ad", 0, 257, 160, 274, 160, 342, 0, 374);
        p(g, "#b6bdb9", 760, 257, 600, 274, 600, 342, 760, 374);
        grad(g, 0, 350, 760, 130, "#c8c5b9", "#aaa497");
        for(int y=350;y<480;) {
            line(g, "#aaa79c", .6f, 0, y, 760, y);
            int step=4+(y-350)/12;
            for(int x=(y%3)*29;x<760;x+=110) {
                line(g, "#b0ab9e", .6f, x, y, x+3, y+step);
            }
            y+=step;
        }
        for(int i=0;i<90;i++) {
            int y=354+(i*37)%125, x=(i*83)%760;
            line(g, "#c9c4b7", .45f, x, y, Math.min(760, x+25+i%30), y);
        }
        for(int x:new int[] {
            25, 258, 485, 704
        }
        ) {
            r(g, x, 278, 31, 70, "#797d75");
            r(g, x+3, 281, 25, 64, "#3e5155");
            r(g, x+23, 311, 2, 9, "#d7c8a3");
        }
        for(int x=30;x<760;x+=70)o(g, x, 247, 8, 3, "#ffffec");
        // Central staircase with widening treads and white rails.
        p(g, "#424642", 335, 264, 425, 264, 469, 381, 291, 381);
        for(int i=0;i<13;i++) {
            double f=i/12.0;
            int y=266+(int)(f*f*105), l=335-(int)(44*f), rr=425+(int)(44*f);
            p(g, "#252a29", l, y, rr, y, rr+3, y+7, l-3, y+7);
            line(g, "#b7b3a2", 1, l, y, rr, y);
        }
        line(g, "#eeeae0", 3, 335, 259, 291, 365);
        line(g, "#eeeae0", 3, 425, 259, 469, 365);
        for(int i=0;i<8;i++) {
            int x=335-i*6, y=260+i*15;
            line(g, "#e8e6dc", 1, x, y, x, y+20);
            line(g, "#e8e6dc", 1, 760-x, y, 760-x, y+20);
        }
        for(int x:new int[] {
            279, 463
        }
        ) {
            grad(g, x, 245, 17, 112, "#f4f2e9", "#c6c9c0");
        }
        r(g, 439, 320, 15, 24, "#263c43");
        o(g, 444, 324, 5, 5, game.getGameState().won()?"#73db9a":"#e45e55");
        // Built-in security room, extending from the soffit to the floor.
        grad(g, 0, 250, 137, 149, "#e5e4dc", "#bcbfb8");
        p(g, "#a2a9a5", 137, 250, 153, 264, 153, 369, 137, 399);
        grad(g, 0, 258, 129, 88, "#a9c3c3", "#506d72");
        r(g, 0, 258, 129, 5, "#e5e5dc");
        r(g, 125, 258, 5, 89, "#e5e5dc");
        for(int x=5;x<120;x+=13)for(int y=267;y<280;y+=12)p(g, "#c2d1ce", x, y, x+8, y, x+4, y+6);
        r(g, 0, 302, 129, 5, "#849b9c");
        r(g, 49, 310, 32, 20, "#26383e");
        r(g, 0, 346, 137, 53, "#e5e2d8");
        p(g, "#b7aa91", 0, 346, 137, 346, 129, 354, 0, 354);
        p(g, "#c4b69d", 0, 355, 39, 369, 0, 398);
        line(g, "#f7ffff", 1.5f, 0, 359, 64, 383);
        line(g, "#f7ffff", 1.5f, 64, 383, 137, 363);
        line(g, "#f7ffff", 1.5f, 0, 398, 137, 398);
        t(g, "SECURITY", 36, 298, 12, "#ffffff");
        if(!game.getGameState().has("Reception note"))p(g, "#f4e4b4", 88, 347, 108, 347, 112, 353, 92, 353);
        // Circular lounge clusters, leaving the central aisle clear.
        lounge(g, 221, 417, 165, "#a32b3d", "#087b92");
        lounge(g, 625, 385, 170, "#087b92", "#a32b3d");
        if(!game.getGameState().has("Atrium pass"))r(g, 620, 390, 17, 9, "#eadbb7");
        Graphics2D small=(Graphics2D)g.create();
        small.translate(174, 355);
        small.scale(.65, .65);
        plant(small, 0, 0);
        small.dispose();
        plant(g, 491, 380);
        Graphics2D tall=(Graphics2D)g.create();
        tall.translate(740, 447);
        tall.scale(1.05, 1.65);
        plant(tall, 0, 0);
        tall.dispose();
        if(hover!=null&&!game.getGameState().won()) {
            r(g, 8, 8, 240, 26, "#17252b");
            t(g, "Inspect: "+hover.getName(), 15, 26, 13, "#f7e1a3");
        }
        if(game.getGameState().won()) {
            r(g, 200, 185, 360, 90, "#17252b");
            t(g, "ATRIUM COMPLETE!", 235, 225, 26, "#f7e1a3");
            t(g, "Room 3 coming next", 310, 250, 14, "#ffffff");
        }
        g.dispose();
    }
}
