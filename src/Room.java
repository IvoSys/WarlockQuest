import java.util.ArrayList;

public class Room {

    protected int id;                           // ID des Raumes für Abgleich mit Schlüsseln, Puzzle-Items, Dialoge usw., von Raumkoordinate abgeleitet (nur Raum 000 hat -1)
    protected String name;                      // Name des Raums
    protected String desc;                      // Beschreibung des Raums
    protected String descDoors;                 // Beschreibung der offenen/geschlossenen Türen
    protected String daimon;                    // Daimon-Kommentar

    protected String descB;                     // Beschreibung des Raums nach Änderung, z.B. Stimmen aus Nachbarraum zu hören, solange Wachen dort nicht besiegt
    protected String daimonB;                   // Daimon-Kommentar nach Ereignis
    protected String descPostBattle;            // Beschreibung des Raumes nach gewonnenem Encounter

    protected boolean doorUnlocked = false;     // Marker, ob Tür aufgeschlossen
    protected String whenUnlocked;              // Text, wenn Tür aufgeschlossen wird
    protected String descDoorsB;                // Beschreibung der offenen/geschlossenen Türen NACH AUFSCHLIESSEN

    protected boolean puzzleSolved = false;     // Marker, ob Rätsel gelöst
    protected String whenSolved;                // Text, wenn Rätsel gelöst wird
    protected String descSolved;                // Beschreibung des Raumes nach gelöstem Rätsel
    protected String daimonSolved;              // Daimon-Kommentar nach gelöstem Rätsel
    protected Item reward;                      // Nach Lösung des Rätsels erhältlicher Gegenstand, wird in Loot-Array verschoben.

    protected Encounter encounter;
    protected boolean encounterBeaten = false;

    protected ArrayList<Item> loot = new ArrayList<>();                     // Liste von erhältlichen Objekten
    protected ArrayList<RoomObject> objects = new ArrayList<>();            // Liste von Objekten im Raum, die näher angesehen oder verwendet werden können

    protected boolean north, east, south, west, up, down;   // In welche Richtungen der Raum verlassen werden kann

    public Room(int ID, String Name, String Description, String Doors, String Daimon, String DescriptionB, String DaimonB, String DescPostBattle, String WhenUnlocked, String DoorsUnlocked, String WhenSolved, String DescSolved, String DaimonSolved, Item RewardItem, Encounter Encounter, boolean North, boolean East, boolean South, boolean West, boolean Up, boolean Down) {
        this.id = ID;
        this.name = Name;
        this.desc = Description;
        this.descDoors = Doors;
        this.daimon = Daimon;

        this.descB = DescriptionB;
        this.daimonB = DaimonB;
        this.descPostBattle = DescPostBattle;

        this.whenUnlocked = WhenUnlocked;
        this.descDoorsB = DoorsUnlocked;

        this.whenSolved = WhenSolved;
        this.descSolved = DescSolved;
        this.daimonSolved = DaimonSolved;
        this.reward = RewardItem;

        this.encounter = Encounter;

        this.north = North;
        this.east = East;
        this.south = South;
        this.west = West;
        this.up = Up;
        this.down = Down;
    }

    public static void describe(){
        boolean first = true;
        System.out.println();
        System.out.println(Player.room.name.toUpperCase());             // RAUMNAME
        System.out.print(Player.room.desc);                             // Raumbeschreibung
        for (Item i : Player.room.loot){                                // Loot-Beschreibung 1, 2, 3
            if (i.descInRoom != null) {
                if (first)
                    System.out.println();
                System.out.print(i.descInRoom);
                first = false;
            }
        }
        System.out.println();
        if (Player.room.descDoors != null) {
            System.out.println(Player.room.descDoors);
        }
    }

    public void useItem(String input){
        boolean found = false;
        for (Item i : Player.inv){
            if (input.contains(i.name.toLowerCase())){              // Wenn Eingabe den Namen eines Items im Inventar enthält und
                if(i.ID == Player.room.id){                         // wenn die puzzleID dieses Items zu der des aktuellen Raums passt, dann …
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
        room.doorUnlocked = true;
        if (room.whenUnlocked != null)              // Text zum Aufschließen des Raums ausgeben
            System.out.println(room.whenUnlocked);
        if (room.descDoorsB != null)                // Türbeschreibungen aktualisieren
            room.descDoors = room.descDoorsB;
        switch (room.id){                           //Individuelle Ereignisse für entriegelte Räume
            case -1:                                            //Legacy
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
        if (room.whenSolved != null) {
            System.out.println(Player.room.whenSolved); // Text zum gelösten Rätsel ausgeben
            System.out.println();
        }
        if (room.reward != null){
            loot.add(room.reward);                  // Belohnung wird in Loot-Array verschoben und kann eingesammelt werden
            room.reward = null;
        }
        if (room.descSolved != null)                // Raumbeschreibung aktualisieren
            room.desc = room.descSolved;
        if (room.daimonSolved != null)              // Daimon-Kommentar aktualisieren
            room.daimon = room.daimonSolved;
        switch (room.id){                           //Individuelle Ereignisse für gelöste Räume
            case -1:
                BuildCastle.castle[0][0][0] = BuildCastle.dungeon000;
                Player.moved = true;
                Daimon.solved000Comment();
                break;
            default:
                System.out.println("DEBUG: Passende IDs, aber kein Case in Room.solve() hinterlegt.");
                break;
        }
        if (i.isConsumed) {                         // Puzzle-Item ggf. aus Inventar nehmen
            Player.inv.remove(i);
        }
        room.puzzleSolved = true;                   // Raum als gelöst markieren
    }

    public boolean useRoomObject(String input){
        boolean found = false;
        for (RoomObject i : Player.room.objects) {
            if (input.equals(i.name.toLowerCase()) || input.equals(i.name2.toLowerCase()) || input.equals(i.name3.toLowerCase()) || input.equals(i.name4.toLowerCase())){
                switch (i.useID) {
                    case 0: System.out.println("Nein."); break;
                    case 21:
                        BuildCastle.kitchen021.south = true;
                        BuildCastle.kitchen021.doorUnlocked = true;
                        BuildCastle.kitchen021.descDoors = BuildCastle.kitchen021.descDoorsB;
                        BuildCastle.pantry011.north = true;
                        BuildCastle.pantry011.doorUnlocked = true;
                        BuildCastle.pantry011.descDoors = BuildCastle.pantry011.descDoorsB;
                        System.out.printf("Du entriegelst die südliche Tür und stößt einen Durchgang zur %s auf.\n", BuildCastle.pantry011.name);
                        break;
                    default: System.out.println("DEBUG: Keine Case für useID in Room.useRoomObject() hinterlegt."); break;
                }
                found = true;
                break;
            }
        }
        return found;
    }


}
