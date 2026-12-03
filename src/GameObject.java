import java.awt.Rectangle;
interface Interactable { void interact(GameFrame game); }
abstract class GameObject implements Interactable {
    private final String name; private final Rectangle bounds;
    GameObject(String name,int x,int y,int w,int h){
    this.name=name;bounds=new Rectangle(x,y,w,h);
    }
    public String getName(){
        return name;
    } 
    public boolean contains(int x,int y){
        return bounds.contains(x,y);
    }
}
class Clue extends GameObject {
 private final String id,detail,entry;
 Clue(String name,int x,int y,int w,int h,String id,String detail,String entry){super(name,x,y,w,h);this.id=id;this.detail=detail;this.entry=entry;}
 public void interact(GameFrame g){g.getGameState().discover(id,entry);g.inspect(getName(),detail);}
}
class Item extends GameObject {
 private final String detail;
 Item(String name,int x,int y,int w,int h,String detail){super(name,x,y,w,h);this.detail=detail;}
 public void interact(GameFrame g){g.getGameState().collect(getName());g.inspect(getName(),detail);}
}
class Door extends GameObject {
 Door(){super("Exit doors",560,181,94,105);}
 public void interact(GameFrame g){g.openKeypad();}
}
class Notice extends GameObject {
 Notice(){super("Campus poster",32,126,55,105);}
 public void interact(GameFrame g){g.inspect(getName(),"Present an event access card, then enter the three-digit security code. Event instructions are on a round table.");}
}
