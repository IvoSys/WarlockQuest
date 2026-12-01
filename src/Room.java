import java.util.ArrayList;

public class Room {

    protected int ID;                           // ID des Raumes für Abgleich mit Schlüsseln, Puzzle-Items, Dialoge usw., von Raumkoordinate abgeleitet (nur Raum 000 hat -1)
    protected String name;                      // Name des Raums
    protected String desc;                      // Beschreibung des Raums
    protected String descB;                     // Beschreibung des Raums nach ???
    protected String descDoors;                 // Beschreibung der offenen/geschlossenen Türen
    protected String descDoorsB;                // Beschreibung der offenen/geschlossenen Türen NACH AUFSCHLIESSEN
    protected String descPostBattle;            // Beschreibung des Raumes nach gewonnenem Encounter
    protected String descSolved;                // Beschreibung des Raumes nach gelöstem Rätsel
    protected String daimon;                    // Daimon-Kommantar
    protected String daimonB;                   // Daimon-Kommnatar nach ???
    protected String daimonSolved;              // Daimon-Kommnatar nach gelöstem Rätsel
    protected String solvedText;                // Text, wenn Rätsel gelöst wird
    protected String unlockedText;              // Text, wenn Tür aufgeschlossen wird
    protected boolean PuzzleSolved = false;     // Marker, ob Rätsel gelöst
    protected boolean DoorUnlocked = false;     // Marker, ob Tür aufgeschlossen
    protected boolean north, east, south, west, up, down;   //In welche Richtungen der Raum verlassen werden kann
    protected boolean hasDialogue;              // Marker, ob Dialog vorhanden
    protected ArrayList<Item> loot = new ArrayList<>();                     // Liste von erhältlichen Objekten
    protected ArrayList<RoomObject> objects = new ArrayList<>();            // Liste von Objekten im Raum, die näher angesehen oder verwendet werden können
    protected Item reward;                      // Nach Lösung des Rätsels erhältlicher Gegenstand, wird in Loot-Array verschoben.

    protected Encounter encounter;
    protected boolean encounterBeaten = false;

    public Room(String name, String desc, String descDoors, String daimon, boolean north, boolean east, boolean south, boolean west, boolean up, boolean down, boolean hasDialogue, int ID) {
        this.name = name;
        this.desc = desc;
        this.descDoors = descDoors;
        this.daimon = daimon;
        this.north = north;
        this.east = east;
        this.south = south;
        this.west = west;
        this.up = up;
        this.down = down;
        this.hasDialogue = hasDialogue;
        this.ID = ID;
    }

    public static void describe(){
        boolean first = true;
        System.out.println();
        System.out.println(Player.room.name.toUpperCase());             // RAUMNAME
        System.out.print(Player.room.desc);                             // Raumbeschreibung; Loot-Beschreibung 1, 2, 3
        for (Item i : Player.room.loot){                                // Tür-Beschreibung
            if (i.descInRoom != null) {
                if (first)
                    System.out.println();
                System.out.print(i.descInRoom);
                first = false;
            }
        }
        if (!first)
            System.out.println();
        if (Player.room.descDoors != null) {
            System.out.println(Player.room.descDoors);
        }
    }

    public void useItem(String input){
        Room room = Player.room;
        boolean found = false;
        for (Item i : Player.inv){
            if (input.contains(i.name.toLowerCase())){              // Wenn Eingabe den Namen eines Items im Inventar enthält und
                if(i.ID == Player.room.ID){                         // wenn die puzzleID dieses Items zu der des aktuellen Raums passt, dann …
                    if (i instanceof Key){                          // a) wenn Item ein Schlüssel ist
                        unlock(i);
                    } else if (i instanceof PuzzleItem){            // b) wenn Item ein Puzzle-Item ist
                        solve(i);
                    }
                } else {
                    System.out.println("Damit kann ich hier nichts anfangen.");
                }
                found = true;
                break;
            }
        }
        if (!found) {                                               // Wenn im Inventar nicht gefunden, dann Raumobjekte ansehen
            found = useRoomObject(input);
        }
        if (!found)
            System.out.println("Nicht zu finden.");
    }

    public void unlock(Item i){                     // Aktuelle Lösung mit "if != null" für automatische Umsetzung oder doch alles in Switch-Case für Übersicht, was wann passiert?
        Room room = Player.room;
        if (room.unlockedText != null)              // Text zum Aufschließen des Raums ausgeben
            System.out.println(room.unlockedText);
        if (room.descDoorsB != null)                // Türbeschreibungen aktualisieren
            room.descDoors = room.descDoorsB;
        switch (room.ID){                           //Individuelle Ereignisse für entriegelte Räume
            case -1:                                            //Zellentür öffnet sich, Raum kann nach Osten verlassen werden
                BuildCastle.castle[0][0][0].east = true;
                Daimon.solved000Comment();
                break;
            case 12:                                            //
                BuildCastle.castle[0][1][2].up = true;
                break;
            default:
                System.out.println("DEBUG: Passende IDs, aber kein Case in Room.unlock() hinterlegt.");
                break;
        }
        if (i.isConsumed)
            Player.inv.remove(i);                   // Schlüssel ggf. aus Inventar nehmen
    }

    public void solve(Item i){
        Room room = Player.room;
        System.out.println(Player.room.solvedText); // Text zum gelösten Rätsel ausgeben
        if (room.reward != null){
            loot.add(room.reward);                  // Belohnung wird in Loot-Array verschoben und kann eingesammelt werden
            room.reward = null;
        }
        if (room.descSolved != null)                // Raumbeschreibung aktualisieren
            room.desc = room.descSolved;
        if (room.daimonSolved != null)              // Daimon-Kommentar aktualisieren
            room.daimon = room.daimonSolved;
        switch (room.ID){                           //Individuelle Ereignisse für gelöste Räume
            default:
                System.out.println("DEBUG: Passende IDs, aber kein Case in Room.solve() hinterlegt.");
                break;
        }
        if (i.isConsumed) {                         // Puzzle-Item ggf. aus Inventar nehmen
            Player.inv.remove(i);
        }
        room.PuzzleSolved = true;                   // Raum als gelöst markieren
    }

    public boolean useRoomObject(String input){
        boolean found = false;
        for (RoomObject i : Player.room.objects) {
            if (input.equals(i.name.toLowerCase()) || input.equals(i.name2.toLowerCase()) || input.equals(i.name3.toLowerCase()) || input.equals(i.name4.toLowerCase())){
                switch (i.useID) {
                    case 0: System.out.println("Nein."); break;
                    default: System.out.println("DEBUG: Keine Case für useID in Room.useRoomObject() hinterlegt."); break;
                }
                found = true;
                break;
            }
        }
        return found;
    }


}
