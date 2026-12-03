import java.util.*;
class GameState {
    private final Map<String,String> clues=new LinkedHashMap<>(); 
    private final Set<String> items=new LinkedHashSet<>(); 
    private boolean won; 
    private int hints;
    public void discover(String id,String entry){
        clues.put(id,entry);}
    public void collect(String item){
    items.add(item);
    } 
    public boolean has(String item){
        return items.contains(item);
    } 
    public int count(){
        return clues.size();
    } 
    public String journal(){
        return clues.isEmpty()?"No clues yet.":String.join("\n",clues.values());
    }
    public String inventory(){
        return items.isEmpty()?"Empty":String.join("  |  ",items);
    } 
    public boolean won(){
        return won;
    } 
    public void win(){
        won=true;
    } 
    public int nextHint(){
        return hints++;
    }
    public void reset(){
        clues.clear();items.clear();
        won=false;
        hints=0;
    }
}
