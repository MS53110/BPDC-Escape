class AtriumRoom extends Room {
 AtriumRoom(){super(false);
 objects.add(new Clue("Innovate banner",290,39,56,110,"innovate","INNOVATE — A maintenance tag shows 6.","Innovate: 6"));
 objects.add(new Clue("Achieve banner",352,39,56,110,"achieve","ACHIEVE — A maintenance tag shows 2.","Achieve: 2"));
 objects.add(new Clue("Lead banner",414,39,56,110,"lead","LEAD — A maintenance tag shows 5.","Lead: 5"));
 objects.add(new Item("Reception note",0,250,137,149,"ATRIUM EVENT CHECKLIST\nRead the banners from left to right: Innovate, Achieve, Lead.\nThe event pass was left on the curved sofa."));
 objects.add(new Item("Atrium pass",540,345,170,85,"BPDC FINAL EXIT PASS\nMain lobby clearance. Pass collected."));
 objects.add(new AtriumExit());
 }
}
class AtriumExit extends GameObject {
 AtriumExit(){super("Final campus exit",315,275,130,110);}
 public void interact(GameFrame g){g.openKeypad();}
}
