class LoungeRoom extends Room {
 LoungeRoom(){super(false);
 objects.add(new Clue("Gaming screen",285,130,190,105,"screen","Tournament scoreboard: the winning team scored 18. Use the units digit.","Gaming screen: 8"));
 objects.add(new Clue("Table tennis table",22,250,186,87,"pool","Practice record: 3 games won. Use that number.","Table tennis table: 3"));
 objects.add(new Clue("Controller",543,211,125,60,"controller","Controller test: six buttons responded. Use that number.","Controller: 6"));
 objects.add(new Item("Tournament note",322,293,116,24,"FINAL ROUND\nCode order: Gaming screen, Controller, Table tennis table.\nThe exit pass is on the blue beanbag."));
 objects.add(new Item("Lounge pass",650,350,100,65,"Final exit pass collected."));
 objects.add(new GameObject("Foosball table",37,367,146,62){public void interact(GameFrame g){g.inspect("Foosball table","A finished foosball match. The tournament note tells you which games matter.");}});
 objects.add(new LoungeExit());
 }
}
class LoungeExit extends GameObject {
 LoungeExit(){super("Final exit",678,151,74,145);}
 public void interact(GameFrame g){g.openKeypad();}
}
class LoungePuzzle extends Puzzle {public boolean checkAnswer(String answer){return "863".equals(answer);}}
