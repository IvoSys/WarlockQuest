import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record GameState(

        int mp,
        int level,

        int curX,
        int curY,
        int curZ,

        Map<String, Integer> inventory,                 // Name/ID → Anzahl
        List<String> spellbook,                         // Namen der Zauber
        Map<String, Integer> demonHp,                   // Name → aktuelle HP

        // Castle
        Map<Integer, List<String>> roomLoot,            // Room.id → Loot-Liste
        Map<String, String> roomObjectLoot,             // Raumobjekt-Name/ID → Item
        Map<Integer, Map<String, Boolean>> roomFlags    // Raum.id → Namen und Werte der Flags
                                                        // Riegel geöffnet, Enc. aktiv, Enc. geschafft, Reward-Item platziert …

) {
    public static GameState capture() {
        Map<String, Integer> inventory = new HashMap<>();
        for (Item i : Player.inventory)
            inventory.put(i.id, i.num);

        List<String> spellbook = new ArrayList<>();
        for (Spell s : Player.spellbook)
            spellbook.add(s.name);

        Map<String, Integer> demonHp = new HashMap<>();
        for (Demon d : Player.team)
            demonHp.put(d.name, d.hp);

        Map<Integer, List<String>> roomLoot = new HashMap<>();
        Map<String, String> roomObjectLoot = new HashMap<>();
        Map<Integer, Map<String, Boolean>> roomFlags =  new HashMap<>();

        // Dreifach verschachtelte For-Schleife, um alle Räume im 3D-Array durchzugehen:
        for (Room[][] a : BuildCastle.castle) {          // Stockwerke im Schloss
            for (Room[] b : a) {                         // Raumzeilen im Stockwerk
                for (Room r : b) {                       // Räume in Raumzeile
                    if (r == null)                       // Absturzursache abfangen
                        continue;

                    List<String> lootList = new ArrayList<>();      // Loot-Liste jedes Raums speichern
                    for (Item i : r.loot)
                        lootList.add(i.id);
                    roomLoot.put(r.id, lootList);

                    for (RoomObject ro : r.objects)                 // Loot aller Raumobjekte speichern
                        if (ro.loot != null)
                            roomObjectLoot.put(ro.id, ro.loot.id);

                    Map<String, Boolean> flags = new HashMap<>();   // Flags speichern
                    flags.put("doorUnlocked", r.doorUnlocked);
                    flags.put("puzzleSolved", r.puzzleSolved);
                    if (r.encounter != null)
                        flags.put("encounterActivated", true);
                    else
                        flags.put("encounterActivated", false);
                    flags.put("encounterBeaten", r.encounterBeaten);
                    roomFlags.put(r.id, flags);
                }
            }
        }

        return new GameState(
                Player.mp,
                Player.level,

                Player.curX,
                Player.curY,
                Player.curZ,

                inventory,
                spellbook,
                demonHp,

                roomLoot,
                roomObjectLoot,
                roomFlags
        );

    }
}


