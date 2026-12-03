import java.awt.*;
import javax.swing.*;

class GameFrame extends JFrame {
 private static final Color NAVY=new Color(17,31,44);
 private static final Color PANEL=new Color(29,47,62);
 private static final Color GOLD=new Color(238,195,105);
 private static final Color MUTED=new Color(190,204,213);
 private final GameState state=new GameState();
 private final Room room=new Room();
 private final RoomPanel scene=new RoomPanel(this,room);
 private final AtriumPanel atrium=new AtriumPanel(this);
 private final LoungePanel lounge=new LoungePanel(this);
 private final JPanel views=new JPanel(new CardLayout());
 private final TitlePanel titlePage=new TitlePanel(this);
 private final EndingPanel endingPage=new EndingPanel(this);
 private int level=1, inspectCount=0;
 private final JLabel title=new JLabel(), stats=new JLabel(), inventory=new JLabel(), message=new JLabel();
 private final JPanel bottomPanel;
 private long start=System.currentTimeMillis();
 private final Timer timer;

 GameFrame(){
  super("BPDC Escape");
  setDefaultCloseOperation(EXIT_ON_CLOSE);
  setLayout(new BorderLayout());
  JPanel top=new JPanel(new BorderLayout(12,0));
  top.setBackground(NAVY);
  top.setBorder(BorderFactory.createEmptyBorder(13,20,13,20));
  title.setForeground(Color.WHITE);
  title.setFont(new Font("SansSerif",Font.BOLD,17));
  stats.setForeground(GOLD);
  stats.setFont(new Font("SansSerif",Font.BOLD,14));
  top.add(title,BorderLayout.WEST);top.add(stats,BorderLayout.EAST);add(top,BorderLayout.NORTH);

  views.setBackground(NAVY);
  views.add(titlePage,"title");
  views.add(scene,"1");       // Level 1: Auditorium
  views.add(lounge,"2");      // Level 2: Recreation room
  views.add(atrium,"3");      // Level 3: Main lobby / final exit
  views.add(endingPage,"ending");
  add(views,BorderLayout.CENTER);

  final JPanel bottom=new JPanel(new GridLayout(3,1,5,5)); bottomPanel=bottom;
  bottom.setBackground(NAVY);
  bottom.setBorder(BorderFactory.createEmptyBorder(9,16,12,16));
  message.setForeground(Color.WHITE);
  message.setFont(new Font("SansSerif",Font.BOLD,14));
  inventory.setForeground(MUTED);
  inventory.setFont(new Font("SansSerif",Font.PLAIN,12));
  bottom.add(message);bottom.add(inventory);
  JPanel buttons=new JPanel(new FlowLayout(FlowLayout.LEFT,8,2));
  buttons.setOpaque(false);
  button(buttons,"HINT",()->{
   String[] h={"Inspect the note on the left round table.","Look at the clock above the exit.","Investigate the podium and projector.","Check the front blue chair on the right.","Use the note to arrange the digits."};
   if(level==2)h=new String[]{"Inspect the tournament note on the centre table.","Check the gaming screen and controller.","Inspect the table tennis table.","Find the pass on the blue beanbag."};
   if(level==3)h=new String[]{"Read the reception desk note.","Inspect the three original banners.","Look on the curved sofa for a pass.","Use the banner digits in the order on the note."};
   showHint(h[Math.min(state.nextHint(),h.length-1)]);
  });
  button(buttons,"CLUE JOURNAL",()->inspect("Clue journal",state.journal()+journalOrder()));
  button(buttons,"RESTART",()->startGame());
  button(buttons,"MAIN MENU",()->showTitle());
  bottom.add(buttons);add(bottom,BorderLayout.SOUTH);
  message.setText("Start the escape to enter the campus.");
  timer=new Timer(1000,e->refresh());
  setMinimumSize(new Dimension(780,620));setSize(980,760);setLocationRelativeTo(null);
  showTitle();
 }
 private String journalOrder(){
  if(level==1&&state.has("Event note"))return "\n\nCODE ORDER: Clock → Podium → Projector";
  if(level==2&&state.has("Tournament note"))return "\n\nCODE ORDER: Gaming screen → Controller → Table tennis table";
  if(level==3&&state.has("Reception note"))return "\n\nCODE ORDER: Innovate → Achieve → Lead";
  return "";
 }
 private void button(JPanel p,String label,Runnable r){
  JButton b=new JButton(label);
  b.setFont(new Font("SansSerif",Font.BOLD,11));
  b.setForeground(Color.WHITE);b.setBackground(new Color(48,72,89));
  b.setFocusPainted(false);b.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(91,117,132)),BorderFactory.createEmptyBorder(8,14,8,14)));
  b.addActionListener(e->r.run());p.add(b);
 }
 GameState getGameState(){return state;}
 void showTitle(){
  timer.stop();bottomPanel.setVisible(false);title.setText("BPDC ESCAPE");stats.setText("");
  message.setText("A campus bully has locked you inside. Find a way out.");
  inventory.setText("");
  ((CardLayout)views.getLayout()).show(views,"title");
 }
 void startGame(){
  state.reset();level=1;inspectCount=0;start=System.currentTimeMillis();timer.start();
  showRoom();
  message.setText("Welcome to the game. This is the auditorium. Look for clues and find the answers.");
  briefing("LEVEL 1  •  AUDITORIUM","Welcome to the game! This is the auditorium. Look for clues and find the answers.\n\nClick an object to inspect.");
 }
 private void showHint(String hint){
  showStyledDialog("FIELD NOTE  •  HINT",hint,"A LITTLE HELP  /  KEEP LOOKING");
 }
 void inspect(String heading,String detail){
  String[] prompts={"Think that's useful?","Are you sure?","Warmer"};
  String prompt=prompts[inspectCount%prompts.length];inspectCount++;
  showStyledDialog(heading,detail,"THE DEVELOPER  /  "+prompt.toUpperCase());
 }
 private void briefing(String heading,String detail){
  showStyledDialog(heading,detail,"LEVEL BRIEFING  /  READ CAREFULLY");
 }
 private void showStyledDialog(String heading,String detail,String eyebrowText){
  JDialog dialog=new JDialog(this,heading,true);
  dialog.setUndecorated(true);
  JPanel card=new JPanel(new BorderLayout(0,12));
  card.setBackground(PANEL);
  card.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(105,130,145),1),
    BorderFactory.createEmptyBorder(20,24,18,24)));
  JLabel eyebrow=new JLabel(eyebrowText);
  eyebrow.setForeground(GOLD);
  eyebrow.setFont(new Font("SansSerif",Font.BOLD,11));
  JLabel headingLabel=new JLabel(heading);
  headingLabel.setForeground(Color.WHITE);
  headingLabel.setFont(new Font("SansSerif",Font.BOLD,21));
  JTextArea body=new JTextArea(detail);
  body.setEditable(false);body.setLineWrap(true);body.setWrapStyleWord(true);
  body.setOpaque(false);body.setForeground(new Color(225,233,237));
  body.setFont(new Font("SansSerif",Font.PLAIN,15));
  body.setBorder(BorderFactory.createEmptyBorder(4,0,4,0));
  body.setColumns(37);body.setRows(Math.max(3,Math.min(8,detail.split("\n").length+1)));
  JPanel text=new JPanel();text.setOpaque(false);text.setLayout(new BoxLayout(text,BoxLayout.Y_AXIS));
  text.add(eyebrow);text.add(Box.createVerticalStrut(7));text.add(headingLabel);text.add(Box.createVerticalStrut(10));text.add(body);
  JButton close=new JButton("GOT IT");
  close.setForeground(NAVY);close.setBackground(GOLD);close.setFont(new Font("SansSerif",Font.BOLD,12));
  close.setFocusPainted(false);close.setBorder(BorderFactory.createEmptyBorder(9,22,9,22));
  close.addActionListener(e->dialog.dispose());
  JPanel footer=new JPanel(new FlowLayout(FlowLayout.RIGHT,0,0));footer.setOpaque(false);footer.add(close);
  card.add(text,BorderLayout.CENTER);card.add(footer,BorderLayout.SOUTH);
  dialog.setContentPane(card);dialog.pack();dialog.setMinimumSize(new Dimension(550,260));
  dialog.setLocationRelativeTo(this);dialog.setVisible(true);
  refresh();
 }
 void refresh(){
  long s=(System.currentTimeMillis()-start)/1000;
  stats.setText(timer.isRunning()?String.format("%02d:%02d  |  %d/3 CLUES",s/60,s%60,state.count()):"");
  inventory.setText(level>=1&&level<=3?"INVENTORY   "+state.inventory():"");
  scene.repaint();atrium.repaint();lounge.repaint();
 }
 private String roomName(){return level==1?"AUDITORIUM":level==2?"RECREATION ROOM":"MAIN LOBBY";}
 private void showRoom(){
  bottomPanel.setVisible(true);
  ((CardLayout)views.getLayout()).show(views,""+level);
  title.setText("BITS PILANI, DUBAI CAMPUS   /   "+roomName());
  refresh();
 }
 void openKeypad(){
  String required=level==1?"Access card":level==2?"Lounge pass":"Atrium pass";
  if(!state.has(required)){
   inspect("ACCESS DENIED","The exit is still locked. Find the room's access pass before entering the code.");return;
  }
  JDialog d=new JDialog(this,"SECURITY ACCESS",true);
  d.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
  JPanel p=new JPanel(new BorderLayout(10,12));
  p.setBackground(PANEL);p.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(105,130,145)),
    BorderFactory.createEmptyBorder(18,20,18,20)));
  JLabel heading=new JLabel("CRACK THE CODE, ESCAPE THE ROOM",SwingConstants.CENTER);
  heading.setForeground(GOLD);heading.setFont(new Font("SansSerif",Font.BOLD,14));
  JLabel display=new JLabel("—  —  —",SwingConstants.CENTER);
  display.setForeground(Color.WHITE);display.setFont(new Font("Monospaced",Font.BOLD,34));
  JPanel keys=new JPanel(new GridLayout(4,3,7,7));keys.setOpaque(false);
  StringBuilder code=new StringBuilder();
  JLabel error=new JLabel("ENTER THE THREE-DIGIT ACCESS CODE",SwingConstants.CENTER);
  error.setForeground(MUTED);error.setFont(new Font("SansSerif",Font.BOLD,10));
  for(String k:new String[]{"1","2","3","4","5","6","7","8","9","CLEAR","0","ENTER"}){
   JButton key=new JButton(k);key.setFont(new Font("SansSerif",Font.BOLD,13));
   key.setForeground(Color.WHITE);key.setBackground(new Color(48,72,89));key.setFocusPainted(false);
   key.setBorder(BorderFactory.createLineBorder(new Color(91,117,132)));
   key.addActionListener(e->{
    if(k.equals("CLEAR"))code.setLength(0);
    else if(k.equals("ENTER")){
     Puzzle puzzle=level==1?new KeypadPuzzle():level==2?new LoungePuzzle():new AtriumPuzzle();
     if(puzzle.checkAnswer(code.toString())){
      d.dispose();advanceLevel();
      return;
     }
     error.setText("INCORRECT CODE  •  TRY AGAIN");code.setLength(0);
    } else if(code.length()<3)code.append(k);
    display.setText(code.length()==0?"—  —  —":String.format("%-3s",code.toString()));
   });
   keys.add(key);
  }
  p.add(heading,BorderLayout.NORTH);p.add(display,BorderLayout.CENTER);p.add(keys,BorderLayout.SOUTH);
  JPanel wrapper=new JPanel(new BorderLayout(0,10));wrapper.setBackground(PANEL);
  wrapper.add(p,BorderLayout.CENTER);wrapper.add(error,BorderLayout.SOUTH);
  d.setContentPane(wrapper);d.pack();d.setResizable(false);d.setLocationRelativeTo(this);d.setVisible(true);
 }
 private void advanceLevel(){
  if(level==1){
   state.reset();level=2;showRoom();
   message.setText("Level 2! Way to go. This is the recreation room. Stay focused and keep searching.");
   briefing("GREAT JOB!","You escaped the auditorium.\n\nLEVEL 2 — RECREATION ROOM\nSmart move. Now search the games area for the next set of clues.\n\nClick an object to inspect.");
  } else if(level==2){
   state.reset();level=3;showRoom();
   message.setText("Level 3! Final room. This is the main lobby. Find your way out of BPDC.");
   briefing("LEVEL CLEAR!","You cleared the recreation room!\n\nLEVEL 3 — MAIN LOBBY\nThis is your final challenge. Find the last pass, crack the code and escape the campus.\n\nClick an object to inspect.");
  } else {
   state.win();timer.stop();
   long seconds=(System.currentTimeMillis()-start)/1000;
   bottomPanel.setVisible(false);
   ((CardLayout)views.getLayout()).show(views,"ending");
   title.setText("BPDC ESCAPE  /  COMPLETE");
   stats.setText(String.format("TIME  %02d:%02d",seconds/60,seconds%60));
   message.setText("Room escaped!");
   inventory.setText("All three levels complete.");
  }
 }
}
