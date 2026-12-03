abstract class Puzzle { public abstract boolean checkAnswer(String answer); }
class KeypadPuzzle extends Puzzle { public boolean checkAnswer(String answer){return "374".equals(answer);} }
class AtriumPuzzle extends Puzzle { public boolean checkAnswer(String answer){return "625".equals(answer);} }
