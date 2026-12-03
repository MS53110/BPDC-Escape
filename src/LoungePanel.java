import java.awt.*;
import java.awt.geom.*;
class LoungePanel extends RoomPanel {
 LoungePanel(GameFrame g){super(g,new LoungeRoom());}
 void grad(Graphics2D g,int x,int y,int w,int h,String a,String b){g.setPaint(new GradientPaint(x,y,Color.decode(a),x,y+h,Color.decode(b)));g.fillRect(x,y,w,h);}
 void line(Graphics2D g,String c,float w,int x,int y,int xx,int yy){color(g,c);g.setStroke(new BasicStroke(w));g.drawLine(x,y,xx,yy);}
 void brick(Graphics2D g,int x,int y,int w,int h){r(g,x,y,w,h,"#65504a");String[] colors={"#8c6153","#79564b","#956b5b","#6d4d43","#a17765"};for(int j=0;j<h/9;j++)for(int i=-1;i<w/22+1;i++){int l=Math.max(x,x+i*22+(j%2)*11),rr=Math.min(x+w,x+i*22+(j%2)*11+20);if(rr>l)r(g,l,y+j*9,rr-l,7,colors[Math.floorMod(i*7+j*3,5)]);}}
 void lamp(Graphics2D g,int x,int y){line(g,"#777a77",1,x,0,x,y-15);for(int i=24;i>0;i-=3){g.setColor(new Color(255,215,145,8));g.fillOval(x-i,y-i,2*i,2*i);}o(g,x-4,y-4,8,8,"#fff0c4");color(g,"#b7a58b");g.setStroke(new BasicStroke(1.4f));g.drawPolygon(new int[]{x,x+15,x+12,x,x-12,x-15},new int[]{y-16,y-6,y+10,y+17,y+10,y-6},6);g.drawLine(x,y-16,x,y+17);g.drawLine(x-15,y-6,x+12,y+10);g.drawLine(x+15,y-6,x-12,y+10);}
 void barrel(Graphics2D g,int x,int y,String c){o(g,x-3,y+47,44,12,"#76624f");grad(g,x,y,38,50,c,Color.decode(c).darker().toString().startsWith("#")?c:String.format("#%06x",Color.decode(c).darker().getRGB()&0xffffff));o(g,x,y-6,38,13,"#303337");for(int k=13;k<48;k+=17)line(g,c,2,x,y+k,x+38,y+k);o(g,x,y+43,38,10,c);}
 void bean(Graphics2D g,int x,int y,int w,String c){
 o(g,x-2,y+35,w+4,17,"#8b735d");
 Path2D b=new Path2D.Double(); b.moveTo(x+2,y+38); b.curveTo(x-3,y+25,x+w*.12,y+14,x+w*.23,y-3); b.curveTo(x+w*.35,y-22,x+w*.61,y-15,x+w*.68,y+2); b.curveTo(x+w*.82,y+10,x+w*.98,y+20,x+w,y+38); b.curveTo(x+w*.85,y+53,x+w*.17,y+53,x+2,y+38); b.closePath();
 Color base=Color.decode(c); g.setPaint(new GradientPaint(x,y-12,base.brighter(),x+w/3,y+48,base.darker()));g.fill(b);
 g.setColor(new Color(0,0,0,55));g.setStroke(new BasicStroke(1));g.draw(new QuadCurve2D.Double(x+5,y+37,x+w*.45,y+49,x+w-4,y+37));g.draw(new QuadCurve2D.Double(x+w*.23,y+1,x+w*.17,y+19,x+w*.31,y+29));g.draw(new QuadCurve2D.Double(x+w*.68,y+3,x+w*.83,y+20,x+w*.73,y+31));
 }
 // Draw seating from above and behind: the main backrest is nearest the viewer.
 void sofa(Graphics2D g){
  o(g,255,447,250,19,"#89735e");
  g.setPaint(new GradientPaint(0,390,Color.decode("#44464a"),0,454,Color.decode("#17191b")));g.fillRoundRect(260,390,240,65,14,14);
  for(int x:new int[]{275,345,415}){g.setPaint(new GradientPaint(0,392,Color.decode("#505256"),0,425,Color.decode("#292b2e")));g.fillRoundRect(x,392,68,32,9,9);}
  for(int x:new int[]{260,484}){g.setPaint(new GradientPaint(0,386,Color.decode("#484a4d"),0,443,Color.decode("#202225")));g.fillRoundRect(x,386,16,56,9,9);}
  g.setPaint(new GradientPaint(0,420,Color.decode("#414347"),0,458,Color.decode("#17191b")));g.fillRoundRect(260,420,240,37,12,12);
  line(g,"#55575a",1,269,425,491,425);line(g,"#242629",1,380,431,380,452);
 }
 void sideSofa(Graphics2D g,int x,int y,boolean left){
  Graphics2D h=(Graphics2D)g.create();h.translate(x,y);if(!left){h.translate(53,0);h.scale(-1,1);}
  o(h,-3,65,59,13,"#89735e");
  h.setPaint(new GradientPaint(0,0,Color.decode("#44464a"),53,70,Color.decode("#191b1d")));h.fillRoundRect(0,0,53,73,12,12);
  for(int yy:new int[]{12,37}){h.setPaint(new GradientPaint(12,yy,Color.decode("#505256"),48,yy+23,Color.decode("#292b2e")));h.fillRoundRect(15,yy,35,24,7,7);}
  h.setPaint(new GradientPaint(0,0,Color.decode("#45474a"),14,0,Color.decode("#202225")));h.fillRoundRect(0,0,15,73,9,9);
  for(int yy:new int[]{0,62}){h.setPaint(new GradientPaint(0,yy,Color.decode("#484a4d"),0,yy+11,Color.decode("#25272a")));h.fillRoundRect(10,yy,43,11,7,7);}
  line(h,"#55575a",1,5,8,5,65);h.dispose();
 }
 void controller(Graphics2D g,int x,int y){
 Graphics2D h=(Graphics2D)g.create();h.translate(x,y);
 Path2D b=new Path2D.Double();b.moveTo(5,2);b.curveTo(10,-1,14,2,19,2);b.lineTo(27,2);b.curveTo(34,-1,38,1,40,7);b.curveTo(44,17,43,23,39,23);b.curveTo(35,23,31,15,28,15);b.lineTo(15,15);b.curveTo(10,15,8,24,4,23);b.curveTo(-2,22,0,11,5,2);b.closePath();h.setColor(Color.decode("#e9ebed"));h.fill(b);h.setColor(Color.decode("#22262c"));h.fillRoundRect(13,3,17,10,4,4);o(h,12,12,6,6,"#22262c");o(h,25,12,6,6,"#22262c");r(h,6,6,3,9,"#33373d");r(h,3,9,9,3,"#33373d");for(int[] pt:new int[][]{{35,5},{32,8},{38,8},{35,11}})o(h,pt[0],pt[1],3,3,"#41464d");h.dispose();
 }
 protected void paintComponent(Graphics gg){Graphics2D g=(Graphics2D)gg.create();g.scale(getWidth()/760.0,getHeight()/480.0);g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
 grad(g,0,0,760,480,"#303437","#b49a7d");r(g,0,0,760,110,"#202426");for(int x=-120;x<850;x+=120)p(g,"#363a3b",x,0,x+35,0,380+(x-380)/2+20,110,380+(x-380)/2,110);for(int y=12;y<100;y+=30)line(g,"#464a49",5,0,y,760,y);
 r(g,0,110,760,182,"#b7b3aa");brick(g,118,110,170,182);brick(g,460,110,68,182);for(int x:new int[]{30,306,393}){r(g,x,117,54,132,"#e4cda2");grad(g,x+2,119,50,128,"#34383b","#494b4b");}p(g,"#8d7767",0,110,18,130,18,300,0,340);grad(g,0,292,760,188,"#ad9275","#d0b18c");for(int y=294;y<480;){line(g,"#9d846c",.7f,0,y,760,y);int step=5+(y-290)/10;for(int x=-40+(y%4)*25;x<760;x+=100)line(g,"#a58b71",.7f,x,y,x-4,y+step);y+=step;}for(int i=0;i<100;i++){int x=i*83%760,y=300+i*37%178;line(g,"#c4a586",.6f,x,y,Math.min(760,x+20+i%35),y);}
 for(int x:new int[]{85,225,370,510,650})lamp(g,x,75+(x%3)*8);
 // Central television and media console.
 brick(g,245,110,270,182);r(g,285,130,190,105,"#171b1e");grad(g,290,135,180,95,"#367b9d","#122d48");t(g,"TOURNAMENT",326,168,15,"#ffffff");t(g,"SCOREBOARD",329,190,14,"#dcecf2");t(g,"PRESS TO VIEW",342,211,9,"#b9d6df");r(g,295,253,170,18,"#ddd7ca");r(g,300,271,5,18,"#493e35");r(g,455,271,5,18,"#493e35");
 // Table tennis and foosball at the left end.
 for(int x:new int[]{43,184}){r(g,x,323,7,40,"#393b3d");}p(g,"#253e60",58,250,172,250,208,326,22,326);p(g,"#35668e",62,253,168,253,201,322,29,322);line(g,"#eeeeee",1,115,253,115,322);line(g,"#eeeeee",1,44,286,185,286);r(g,43,276,144,10,"#b9c3c6");for(int x=44;x<187;x+=5)line(g,"#65737a",.5f,x,276,x,286);o(g,144,301,5,5,"#ffffff");o(g,75,299,16,10,"#b83338");line(g,"#d5ad80",3,84,304,93,310);
 // Foosball cabinet with rods and miniature players.
 r(g,48,425,8,35,"#353536");r(g,170,425,8,35,"#353536");p(g,"#a62e31",62,365,163,365,188,425,34,425);p(g,"#397354",67,370,158,370,177,415,45,415);p(g,"#7e2025",34,425,188,425,188,438,34,438);for(int j=0;j<5;j++){int y=375+j*9;line(g,"#c8c9c7",2,42-j*2,y,180+j*2,y);for(int i=0;i<3;i++)r(g,78+i*29,y-4,5,9,j%2==0?"#e2b63d":"#d83c40");}o(g,112,394,5,4,"#ffffff");
 // PS5 station on right.
 r(g,550,140,108,68,"#191d20");grad(g,554,144,100,60,"#426f9a","#182b46");t(g,"PS5",590,177,15,"#ffffff");r(g,543,251,125,12,"#51433a");r(g,550,263,5,30,"#39332e");r(g,655,263,5,30,"#39332e");o(g,631,247,25,5,"#302a25");r(g,639,211,9,40,"#20252b");p(g,"#e7e9e8",635,210,640,213,640,251,633,251);p(g,"#f7f7f5",648,211,652,207,655,251,648,251);controller(g,574,228);
 bean(g,535,333,77,"#b82e36");bean(g,550,414,77,"#47935c");bean(g,650,367,100,"#236cb5");if(!game.getGameState().has("Lounge pass"))r(g,695,386,18,10,"#f1e0ad");
 // Three-piece black seating arrangement; open towards the television.
 sideSofa(g,223,337,true);sideSofa(g,484,337,false);sofa(g);
 // Low centre table with tournament instructions.
 o(g,326,331,108,12,"#8d745d");r(g,335,316,5,19,"#49372c");r(g,420,316,5,19,"#49372c");p(g,"#76533d",335,293,425,293,438,317,322,317);if(!game.getGameState().has("Tournament note"))p(g,"#f3e1ae",357,299,386,299,390,311,354,311);
 // Fictional final exit, kept clear of furniture.
 r(g,690,151,62,145,"#49433e");r(g,696,157,50,139,"#30383a");r(g,730,207,3,20,"#d6c7a6");t(g,"EXIT",707,145,12,"#d9e6d3");r(g,678,220,10,18,"#202b30");o(g,681,223,4,4,"#e65d50");
 if(hover!=null&&!game.getGameState().won()){r(g,8,8,240,26,"#17252b");t(g,"Inspect: "+hover.getName(),15,26,13,"#f7e1a3");}if(game.getGameState().won()){r(g,180,185,400,90,"#17252b");t(g,"CAMPUS ESCAPED!",230,225,28,"#f7e1a3");t(g,"All three rooms complete",290,250,14,"#ffffff");}g.dispose();}
}
