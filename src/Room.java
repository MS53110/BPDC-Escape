import java.util.*;
class Room {
    protected final List<GameObject> objects = new ArrayList<>();
    Room() {
        this(true);
    }
    Room(boolean seminar) {
        if (!seminar)return;
        objects.add(new Clue("Projector", 190, 132, 340, 111, "screen", "DISPLAY TEST\n\n●  ●  ●  ●\n\nCount the active indicators. This is the projector digit.", "Projector: 4"));
        objects.add(new Clue("Podium", 138, 213, 51, 76, "podium", "BPDC — GUEST SPEAKER PASS\n\n07\n\nUse the last digit.", "Podium: 7"));
        objects.add(new Clue("Wall clock", 577, 133, 36, 36, "clock", "The minute hand points to 3. A maintenance sticker says: use the minute hand's number.", "Clock: 3"));
        objects.add(new Item("Event note", 84, 378, 128, 45, "BPDC EVENT CHECKLIST\nCode order: Clock → Podium → Projector.\nAccess card: front blue chair on the right."));
        objects.add(new Item("Access card", 523, 424, 57, 56, "BITS PILANI DUBAI CAMPUS\nEVENT ACCESS\nEvent staff — seminar hall clearance.\nCard collected."));
        objects.add(new Door());
    }
    GameObject at(int x, int y) {
        for (GameObject o:objects)if (o.contains(x, y))return o;
        return null;
    }
}
