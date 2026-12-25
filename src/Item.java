public abstract class Item {

    protected String id;
    protected String name;
    protected String desc;
    protected String nameVague;
    protected String descInRoom;           // Room.describe() geht Loot-Liste des Raumes durch und hängt für jedes Item diese Variable an die Raumbeschreibung an. Wurde Item bereits gelootet, wird es nicht mehr erwähnt!
    protected String onPickup;             // String beim Einsammeln
    protected int num = 1;
    protected boolean isConsumed = true;
    protected int keyID = 0;               // ID für Schlüssel und Rätselitems, wird mit der ID des Raums abgeglichen, 0 für neutral, room000 stattdessen -1
    protected int combiID = 0;             // ID zum Kombinieren zweier Items. Zwei Items mit gleicher combiID können kombiniert werden, Items mit combiID  0 können nicht kombiniert werden, daher Standardwert.
                                           // Negative combiID für Bündel – mit "u.(name)" verwenden, um auszupacken. Bündel wird gelöscht, Inhalt kommt ins Inventar.

    public static void consume(Item itemConsumed) {
        if (Player.inventory.contains(itemConsumed)) {
            int i = Player.inventory.indexOf(itemConsumed);
            Player.inventory.get(i).num--;
            System.out.printf(Format.indent + "%s verbraucht \n", Player.inventory.get(i).name);
            if  (Player.inventory.get(i).num <= 0) {
                Player.inventory.remove(i);
            }
        } else {
            Format.printText("Item nicht im Inventar.");
        }
    }
    public static boolean consumeMult(Item itemConsumed, int numConsumed) {
        boolean success = false;

        if (Player.inventory.contains(itemConsumed)) {
            int i = Player.inventory.indexOf(itemConsumed);
            if (Player.inventory.get(i).num >= numConsumed) {
                Player.inventory.get(i).num -= numConsumed;
                success = true;
                System.out.printf(Format.indent + "%dx %s verbraucht", numConsumed, Player.inventory.get(i).name);
            } else {
                System.out.printf(Format.indent + "Nicht ausreichend vorhanden: %s \n", itemConsumed.name);
            }
            if  (Player.inventory.get(i).num <= 0) {
                Player.inventory.remove(i);
                System.out.println(", Vorrat erschöpft.");
            } else {
                System.out.println(".");
            }
        } else {
            Format.printText("Item nicht im Inventar.");
        }
        return success;
    }
    public static void obtain(Item itemObtained) {
        if (Player.inventory.contains(itemObtained)) {
            int i = Player.inventory.indexOf(itemObtained);
            Player.inventory.get(i).num++;
        } else {
            Player.inventory.add(itemObtained);
        }
        System.out.printf(Format.indent + "%s erhalten \n", itemObtained.name);
    }
    public static void obtainMult(Item itemObtained, int numObtained) {
        if (Player.inventory.contains(itemObtained)) {
            int i = Player.inventory.indexOf(itemObtained);
            Player.inventory.get(i).num += numObtained;
        } else {
            Player.inventory.add(itemObtained);
            Player.inventory.getLast().num = numObtained;
        }
        System.out.printf("%dx %s erhalten \n", numObtained, itemObtained.name);
    }
    public static void unpack(String input){
        Item toUnpack = null;
        int id = 0;

        for (Item i : Player.inventory) {
            if (i.name.toLowerCase().equals(input) || i.nameVague.toLowerCase().equals(input)) {
                toUnpack = i;
                id = i.combiID;
            }
        }
        switch (id) {
            case -1:
                obtain(BuildItems.evoc01);
                obtain(BuildItems.scrollViciousSeed);
                obtain(BuildItems.scrollBloodletting);
                Player.inventory.remove(toUnpack);
                System.out.println();
                Format.printText("Schriftrollen! … Drei von etlichen mehr. Die Wachen müssen einen Großteil deiner Pergamente und Trankzutaten gestohlen haben. \nOb diese Proleten überhaupt lesen können? Hoffentlich treiben sie mit deinen wertvollen Formeln keinen Mumpitz.");
                break;
                    /*case -2:
                        obtainItem();
                        obtainItem();
                        System.out.println("");
                        break;
                    case -3:
                        obtainItem();
                        obtainItem();
                        System.out.println("");
                        break;*/
            default:
                System.out.println("DEBUG: Item-Bündel konnte nicht aufgelöst werden, Case-Zuordnung in Item.unpack() nicht möglich."); break;
        }
    }
    public static void combine(String input1, String input2) {
        if (input1.equals(input2)) {                // Abbruch, wenn zweimal gleiches Item eingegeben wurde
            Format.printText("Das funktioniert nur mit zwei unterschiedlichen Gegenständen.");
        } else {
            Item item1 = null;
            Item item2 = null;

            if (input1.equals("daimon") || input2.equals("daimon"))
                Format.printText("DAIMON: \"Denk nicht mal dran!\"");

            for (Item i : Player.inventory) {                                // Inventar durchgeben,
                if (input1.equals(i.name.toLowerCase())) {      // wenn input mit Namen eines Items genau übereinstimmt
                    item1 = i;                                  // Item in Wegwerfvariable speichern
                }
                if (input2.equals(i.name.toLowerCase())) {      // für zweiten Input auch
                    item2 = i;
                }
            }
            // Abbruch, wenn eine oder beide Variablen nicht befüllt wurden, d.h. die angegebenen Items nicht im Inventar sind
            if (item1 == null && item2 == null)
                Format.printText("Du hast nichts davon.");
            else if (item1 == null)
                Format.printText("Den ersten Gegenstand hast du nicht.");
            else if (item2 == null)
                Format.printText("Den zweiten Gegenstand hast du nicht.");
            else {

                // Items sind im Inventar
                // Wenn eine ID = 10, könnte eine Verstärkung durchgeführt werden
                if ((item1.combiID == 10) || item2.combiID == 10) {                 // Ein Item ist Katalysator …
                    if ((item1.combiID == 11) || item2.combiID == 11)               // … ein Item ist Heiltrank1
                        obtain(BuildItems.potHealth2);                   //  -> Heiltrank2
                    else if ((item1.combiID == 110) || item2.combiID == 110)        // … ein Item ist Heiltrank2
                        obtain(BuildItems.potHealth3);                   //  -> Heiltrank3
                    else if ((item1.combiID == 22) || item2.combiID == 22)          // … ein Item ist Manatrank1
                        obtain(BuildItems.potMana2);                     //  -> Manatrank2
                    else if ((item1.combiID == 220) || item2.combiID == 220)        // … ein Item ist Manatrank2
                        obtain(BuildItems.potMana3);                     //  -> Manatrank3
                    else
                        Format.printText("Dieser Gegenstand kann nicht mit einem Katalysator verstärkt werden.");

                    consume(item1);
                    consume(item2);

                    // Abbruch, wenn IDs unterschiedlich oder 0 sind – diese Items können nicht kombiniert werden können
                } else if ((item1.combiID != item2.combiID) || item1.combiID == 0) {
                    Format.printText("Diese beiden Gegenstände lassen sich nicht kombinieren.");

                    // Items sind im Inventar vorhanden und können kombiniert werden.
                } else {

                    // Zutaten verbrauchen und Item erzeugen
                    consume(item1);
                    consume(item2);

                    if (item1.combiID == 1) {               // 2x id 1 -> Heiltrank (id 11)
                        obtain(BuildItems.potHealth1);
                    } else if (item1.combiID == 2) {        // 2x id 2 -> Manatrank (id 22)
                        obtain(BuildItems.potMana1);
                    } else if (item1.combiID == 3) {        // 2x id 3 -> Trank (id 33)
                        //Item.obtainItem(WorldBuilder.);
                        Format.printText("PLATZHALTER: Dies erzeugt Trank mit Combi-ID 33");
                    } else if (item1.combiID == 4) {        // 2x id 4 -> Trank (id 44)
                        //Item.obtainItem(WorldBuilder.);
                        Format.printText("PLATZHALTER: Dies erzeugt Trank mit Combi-ID 44");
                    } else if (item1.combiID == 5) {        // 2x id 5 -> Level-up-Trank (id 55)
                        obtain(BuildItems.potLevelUp);

                    } else if (item1.combiID == 12) {        // 2x id 12 -> Käsebrot
                        obtain(BuildItems.cheeseBread);
                    } else if (item1.combiID == 13) {        // 2x id 13 -> Sandwich
                        obtain(BuildItems.sandwich);
                    } else if (item1.combiID == 14) {        // 2x id 14 ->
                        //Item.obtainItem(WorldBuilder.);
                    } else if (item1.combiID == 15) {        // 2x id 15 ->
                        //Item.obtainItem(WorldBuilder.);
                    }
                }
            }
        }
    }}

class CoreItem extends Item {
    public CoreItem(String id, String name, String desc) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.keyID = 0;
        this.combiID = 0;
        this.nameVague = "";
    }
}
class GeneralItem extends Item {
    public GeneralItem(String id, String name, String nameVague, String desc, String descInRoom, String onPickup, int roomID, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.descInRoom = descInRoom;
        this.onPickup = onPickup;
        this.keyID = roomID;
        this.combiID = combiID;
    }
}
class Key extends Item {

    public Key(String id, String name, String nameVague, String desc, String descInRoom, String onPickup, int roomID, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.descInRoom = descInRoom;
        this.onPickup = onPickup;
        this.keyID = roomID;
        this.combiID = combiID;
    }
}
class PuzzleItem extends Item {

    public PuzzleItem(String id, String name, String nameVague, String desc, String descInRoom, String onPickup, int roomID, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.descInRoom = descInRoom;
        this.onPickup = onPickup;
        this.keyID = roomID;
        this.combiID = combiID;
    }
}

class Ingredience extends Item {

    public Ingredience(String id, String name, String nameVague, String desc, String descInRoom, String onPickup, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.descInRoom = descInRoom;
        this.onPickup = onPickup;
        this.combiID = combiID;
    }
}
abstract class Potion extends Item{

    protected int str;

    public Potion() {}

    public static void drink(String trank) {
        for (Item i : Player.inventory) {
            if (i instanceof Potion && i.name.toLowerCase().equals(trank)) {
                if (((Potion) i).effect()) {
                    Item.consume(i);
                    break;
                }
            }
        }
    }

    public abstract boolean effect();

}
class Healthpotion extends Potion{

    public Healthpotion(String id, String name, String nameVague, String desc, int str, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.str = str;
        this.combiID = combiID;
    }

    @Override
    public boolean effect() {
        int count = 1;
        int pick;
        boolean success = false;
        WarlockQuest.sc.useDelimiter("\\R");

        if (Player.team.isEmpty()) {
            Format.printText("Du hast keine Dämonen, die du heilen könntest.");
        } else {

            for (Demon d : Player.team) {
                System.out.printf(Format.indent + "[%d] %s \t", count, d.name);
                if (d.ko)
                    System.out.println(">> BESIEGT <<");
                else
                    System.out.printf(" (%d/%d HP) \n", d.hp, d.hpMax);
            }
            Format.printText("Welchem Dämon willst du den Trank einflößen?");
            System.out.print(Format.indent + "> ");
            pick = WarlockQuest.sc.nextInt();

            Demon healedDemon = Player.team.get(pick - 1);

            if (healedDemon.hp == healedDemon.hpMax) {
                System.out.printf(Format.indent + "%s ist nicht verletzt", healedDemon.name);
            } else {
                healedDemon.hp += str;
                healedDemon.ko = false;             // falls Heiltränke wiederbeleben können sollen, sonst stattdessen in if-Bedingung aufnehmen.
                success = true;
                if (healedDemon.hp >= healedDemon.hpMax) {
                    healedDemon.hp = healedDemon.hpMax;
                    Format.printText(healedDemon.name + " wurde vollständig geheilt.");
                } else {
                    System.out.printf(Format.indent + "%s wurde auf %d/%d HP geheilt.\n", healedDemon.name, healedDemon.hp, healedDemon.hpMax);
                }
            }
        }
        return success;
    }
}
class Levelpotion extends Potion {

    public Levelpotion(String id, String name, String nameVague, String desc, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.combiID = combiID;
    }

    public boolean effect() {
        return Player.levelUp();
    }
}
class Manapotion extends Potion{

    public Manapotion(String id, String name, String nameVague, String desc, int str, int combiID) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.str = str;
        this.combiID = combiID;
    }

    @Override
    public boolean effect() {
        boolean sucess = false;

        if (Player.mp == Player.mpMax) {
            System.out.println("Maleficarius ist nicht erschöpft.");
        } else {
            Player.mp += str;
            sucess = true;
            if (Player.mp > Player.mpMax) {
                Player.mp = Player.mpMax;
            }
        }
        if (sucess && Player.mp == Player.mpMax) {
            System.out.println("Maleficarius ist wieder vollständig erfrischt. ");
        } else if (sucess)
            System.out.printf("Maleficarius fühlt sich erfrischt und hat nun %d/%d MP. ", Player.mp, Player.mpMax);

        return sucess;
    }
}

class Evocation extends Item {

    String demonName;
    String hint;

    public Evocation(String id, String scrollTitle, String nameVague, String desc, String onPickup, String demonName, String hint) {
        name = scrollTitle;                     //Name der Beschwörungsformel
        this.nameVague = nameVague;
        this.desc = desc;                       //Text mit Rätsel zum trueName des Dämonen
        this.onPickup = onPickup;
        this.demonName = demonName;   //Kann mit name-Variablen des Dämonen abgeglichen werden
        this.hint = hint;
    }

    public static void bind() {
        boolean success = false;
        Format.printText("Du machst dich bereit, einen neuen Dämon zu versklaven. Gib seinen wahren Namen ein, und sei genau!");
        System.out.print(Format.indent + "> ");
        WarlockQuest.input = WarlockQuest.sc.nextLine().trim();                     // Nutzer gibt ein, was er für wahren Namen eines Dämonen hält.
        for (int i = 0; i < BuildItems.freeDem.size(); i++) {                     // Liste durchgehen und
            if (BuildItems.freeDem.get(i).name.equalsIgnoreCase(WarlockQuest.input)) {  // Dämon finden, dessen name mit der Eingabe übereinstimmt.
                Demon toBind = BuildItems.freeDem.get(i);                         // Treffer für Lesbarkeit in temp-Variablen speichern.

                if (Player.team.contains(toBind)) {                                 // Prüfen, ob dieser Dämon bereits gebunden wurde.
                    Format.printText("Diesen Dämon hast du bereits gebunden.");

                } else {                                                            // Wenn nicht, dann
                    for (Item j : Player.inventory) {                                     // Inventar durchgehen und prüfen,
                        if (j.name.contains("Beschwörungsformel") && !j.name.contains("des vertrauten Geistes")) {
                            if (((Evocation) j).demonName.equals(toBind.name)) { // ob Beschwörungsformel für diesen Dämon in Besitz ist
                                Player.inventory.remove(j);                                   // Wenn ja, kann Formel vernichtet und Dämon gebunden werden.
                                toBind.toPlayerLevel();                                 // Dämon-Stufe anpassen und …
                                Player.team.add(toBind);                                // endlich ins Team aufnehmen!
                                Format.printText(toBind.textWhenBound);
                                System.out.println();
                                success = true;                                         // Den Prozess als erfolgreich kennzeichnen und Schleife abbrechen.
                                if (toBind.name.equals(BuildItems.dem01.name)) {
                                    Format.printDaimon("Yeah, mit diesem Viech zeigen wir den Wachen, wo der Hammer hängt!");
                                    BuildCastle.dorm012.daimon = BuildCastle.dorm012.daimonB;
                                }
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (!success)                   // Wenn das Ganze nicht funktioniert hat, anderen Text ausgeben
            Format.printText("Hämisches Gelächter hämmert in deinem Schädel hin und her wie der Klöppel eine Glocke. Dieses Mal hast du keinen neuen Diener erhalten.");
    }
    public static void hint() {
        boolean found = false;
        for (Item i : Player.inventory)
            if (i instanceof Evocation) {
                System.out.println(Format.indent + ((Evocation) i).hint);
                found = true;
            }
        if (!found)
            Format.printText("Keine ungelöste Beschwörungsformel im Inventar.");

    }
}
class Spellscroll extends Item {

    String nameSpell;

    public Spellscroll(String id, String name, String nameVague, String desc, String descInRoom, String onPickup, String nameSpell) {
        this.id = id;
        this.name = name;
        this.nameVague = nameVague;
        this.desc = desc;
        this.descInRoom = descInRoom;
        this.onPickup = onPickup;
        this.nameSpell = nameSpell;
    }
}

