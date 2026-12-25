import java.util.ArrayList;

public class Player {

    static int mp = 50;
    static int mpMax = 50;
    static int spellpower = 10;
    static int level = 1;

    static ArrayList<Item> inventory = new ArrayList<>();
    static ArrayList<Spell> spellbook = new ArrayList<>();
    static ArrayList<Demon> team = new ArrayList<>();
    static int counterKO;

    //Position
    static int curX = 0;
    static int curY = 0;
    static int curZ = 0;
    static Room room = BuildCastle.castle[curX][curY][curZ];
    static boolean moved = true;


    public static void move(String input) {
        if ((input.contains("nord") || input.equals("n")) && room.north) {
            curY++;
            moved = true;
            Format.printText("Du gehst nach Norden.");
        } else if ((input.contains("ost") || input.equals("o")) && room.east) {
            curX++;
            moved = true;
            Format.printText("Du gehst nach Osten.");
        } else if ((input.contains("süd") || input.equals("s")) && room.south) {
            curY--;
            moved = true;
            Format.printText("Du gehst nach Süden.");
        } else if ((input.contains("west") || input.equals("w")) && room.west) {
            curX--;
            moved = true;
            Format.printText("Du gehst nach Westen.");
        } else if ((input.contains("hoch") || input.equals("h") || input.contains("oben")) && room.up) {
            curZ++;
            moved = true;
            Format.printText("Du gehst nach oben.");
        } else if ((input.contains("runter") || input.equals("r") || input.contains("unten")) && room.down) {
            curZ--;
            moved = true;
            Format.printText("Du gehst nach unten.");
        } else {
            Format.printText("Hier geht es nicht weiter.");
        }
        System.out.println();
    }
    public static void examine(String input) {
        boolean inInv = false;
        boolean inRoomLoot = false;
        boolean inRoomObjects = false;
        boolean isPerson = false;

        for (Item i : inventory) {                                // Inventar durchsuchen,
            if (input.contains(i.name.toLowerCase())) {     // bei Treffer Beschreibung ausgeben
                Format.printText(i.desc);
                if (i == BuildItems.bagAlche) {             // Bei bestimmten Items außerdem Methode starten
                    System.out.println();
                    showIngredients();
                }
                else if (i == BuildItems.bagPotions) {
                    System.out.println();
                    showPotions();
                }
                else if (i == BuildItems.bookCodex) {
                    System.out.println();
                    showDemons();
                }
                else if (i == BuildItems.bookSpells) {
                    System.out.println();
                    showSpells();
                }
                inInv = true;
                break;
            }
        }

        if (!inInv) {                                       // Wenn nichts in Inventar, Raum-Loot durchsuchen,
            for (Item i : Player.room.loot) {
                if (input.contains(i.nameVague.toLowerCase()) || input.contains(i.name.toLowerCase())) {
                    Format.printText(i.desc);
                    inRoomLoot = true;
                    break;
                }
            }
            if (!inRoomLoot) {                              // Wenn kein Treffer, in Loot von Raum-Objekten nachsehen
                for (RoomObject o : room.objects) {
                    if (o.loot != null && (input.equals(o.loot.name.toLowerCase()) || input.equals(o.loot.nameVague.toLowerCase()))) {
                        Format.printText(o.loot.desc);
                        inRoomLoot = true;
                        break;
                    }
                }
            }
        }

        if (!inInv && !inRoomLoot) {                        // Wenn kein Treffer, Raum-Objekte selbst prüfen und zutreffende Beschreibung ausgeben
            for (RoomObject o : room.objects) {
                if (input.equals(o.name.toLowerCase()) || input.equals(o.name2.toLowerCase()) || input.equals(o.name3.toLowerCase()) || input.equals(o.name4.toLowerCase())) {
                    if (o.loot != null)
                        Format.printText(o.descFull);
                    else
                        Format.printText(o.descEmpty);

                    inRoomObjects = true;
                    break;
                }
            }
        }

        if (!inInv && !inRoomLoot && !inRoomObjects) {      // Will Spieler vll mehr über Mal oder Daimon wissen?
            if (input.equals("maleficarius") || input.equals("mal")) {
                Format.printText(Descriptions.malDesc);
                isPerson = true;
            } else if (input.equals("daimon")) {
                Format.printText(Descriptions.daimonDesc);
                isPerson = true;
            }
        }


        if (!inInv && !inRoomLoot && !inRoomObjects && !isPerson) {       // Zonk
            Format.printText("Nicht zu finden.");
        }

    }
    public static void loot(String input) {
        boolean received = false;
        boolean lootExists = false;

        if (!room.loot.isEmpty()) {                      // In Raum suchen
            for (Item i : room.loot) {
                if (input.contains(i.name.toLowerCase()) || input.contains(i.nameVague.toLowerCase())) {
                    if (i instanceof Spellscroll) {
                        Format.printText("Du erhältst die " + i.name + ".");
                        Spell.learnOnTake(((Spellscroll) i).nameSpell);
                    } else {
                        inventory.add(i);
                        System.out.printf(Format.indent + "Du nimmst an dich: %s \n", i.name);
                        if (i.onPickup != null)
                            Format.printText(i.onPickup);
                    }
                    room.loot.remove(i);
                    switch (room.id) {                           // Individuelle Ereignisse
                        case 2:
                            room.daimon = room.daimonB;          // Neuer Daimon-Hinweis
                    }
                    received = true;
                    break;
                }
            }
        }

        if (!room.objects.isEmpty()) {        // In Raumobjekten suchen
            for (RoomObject o : room.objects) {
                if (o.loot != null && (o.loot.name.toLowerCase().equals(input) || o.loot.nameVague.toLowerCase().equals(input))) {
                    if (o.loot instanceof Spellscroll) {
                        Format.printText("Du erhältst die " + o.loot.name + ".");
                        Spell.learnOnTake(((Spellscroll) o.loot).nameSpell);
                    } else {
                        inventory.add(o.loot);
                        System.out.print(Format.indent);
                        System.out.printf("Du nimmst an dich: %s \n", o.loot.name);
                    }
                    o.loot = null;
                    received = true;
                    break;
                }
            }
        }

        if (!received) {       // Wenn nichts erhalten, Raumobjekte prüfen und tryLoot ausgeben
            for (RoomObject o : room.objects) {
                if (input.equals(o.name.toLowerCase()) || input.equals(o.name2.toLowerCase()) || input.equals(o.name3.toLowerCase()) || input.equals(o.name4.toLowerCase())) {
                    Format.printText(o.tryLoot);
                    received = true;
                    break;
                }
            }
        }

        if (!received) {                            // Wenn immer noch nichts erhalten,
            if (!room.loot.isEmpty()) {             // prüfen, ob grundsätzlich Loot vorhanden
                lootExists = true;
            } else {
                for (RoomObject o : room.objects) {
                    if (o.loot != null) {
                        lootExists = true;
                        break;
                    }
                }
            }
        }

        if (!received && !lootExists) {                     // Wenn gar kein Loot vorhanden, Hinweis ausgeben.
            Format.printText("Hier gibt es nichts zu holen.");
        }
        else if (!received) {                               // Wenn Loot vorhanden, aber nichts erhalten wurde
            Format.printText("Leider nicht.");
        }

    }

    public static void showInv() {
        Format.printMenuHeader("Inventar");
        boolean empty = true;
        for (Item i : inventory) {
            if ((i instanceof Ingredience) || (i instanceof Potion) || (i instanceof CoreItem))
                continue;
            System.out.printf(Format.indent + "· %s ", i.name);
            if (i.num > 1)
                System.out.printf("[%d] \n", i.num);
            else
                System.out.println();
            empty = false;
        }
        if (empty) {
            Format.printText("[Kein einziger Gegenstand]");
        }
        System.out.println();

        Format.printMenuSubHeader("Tränke");
        //System.out.println("Verwende diese Tränke AUSSERHALB von Kämpfen:");
        boolean noPotion = true;
        for (Item i : inventory) {
            if (i instanceof Potion) {
                System.out.printf(Format.indent + "· %s [%d]\n", i.name, i.num);
                Format.printText("  " + i.desc);
                noPotion = false;
            }
        }
        if (noPotion) {
            Format.printText("[Kein einziger Trank]");
        }
        System.out.println();

        Format.printMenuSubHeader("Alchemiezutaten");
        //System.out.println("Braue Tränke aus diesen Zutaten:");
        boolean noIngred = true;
        for (Item i : inventory) {
            if (i instanceof Ingredience) {
                System.out.printf(Format.indent + "· %s [%d] \n", i.name, i.num);
                noIngred = false;
            }
        }
        if (noIngred) {
            Format.printText("[Keine einzige Zutat]");
        }
        System.out.println();

        Format.printMenuSubHeader("Wichtige Habseligkeiten");
        for (Item i : inventory) {
            if (i instanceof CoreItem) {
                System.out.printf(Format.indent + "· %s \n", i.name);
            }
        }
        Format.printMenuFooter();
    }
    public static void showIngredients() {
        boolean noIngred = true;
        Format.printMenuHeader("Alchemiezutaten");
        for (Item i : inventory) {
            if (i instanceof Ingredience) {
                System.out.printf(Format.indent + "· %s [%d] \n", i.name, i.num);
                noIngred = false;
            }
        }
        if (noIngred) {
            Format.printText("[Keine einzige Zutat]");
        }
        Format.printMenuFooter();
    }
    public static void showDemons() {
        Format.printLineHeader(BuildItems.bookCodex.name);
        for (Demon d : Player.team) {
            System.out.print(Format.indent + d.name.toUpperCase());
            System.out.println(", " + d.altName);
            System.out.printf(Format.indent + "Leben: %3d/%-3d HP      Macht: %d      Gewandheit: %d\n", d.hp, d.hpMax, d.power, d.dex);
            Format.printText(d.desc);
            System.out.println();
            Format.printText("1. " + d.attackName);
            Format.printText(d.attackDesc);
            Format.printText("2. " + d.aoeAttackName);
            Format.printText(d.aoeAttackDesc);
            Format.printText("3. " + d.selfBuffName);
            Format.printText(d.selfBuffDesc);
            Format.printLineDivider("-");
            System.out.println();
        }
        Format.printText("DAIMON, der Vertraute");
        Format.printText("Das Teufelchen auf deiner Schulter.");
        Format.printLineFooter();
    }
    public static void showSpells() {
        boolean empty = true;
        int count = 0;
        Format.printLineHeader("Zauberbuch");
        for (Spell i : spellbook) {
            count++;
            System.out.printf(Format.indent + "%d) %s \n", count, i.name.toUpperCase());
            System.out.printf(Format.indent + "Manakosten: %d ", i.mpCost);
            if (i.dur != 0)
                System.out.printf("\t\tDauer: %d Runden\n", i.dur);
            else
                System.out.println();
            System.out.printf(Format.indent + "%s \n\n", i.desc);
            empty = false;
        }
        if (empty) {
            Format.printText("Alle beschrifteten Seiten wurden herausgerissen. \nFinde Schriftrollen und trage neue Zauber ein!");
        }
        Format.printLineFooter();
    }
    public static void showPotions() {
        boolean noPotion = true;
        Format.printMenuHeader("Tränke");
        for (Item i : inventory) {
            if (i instanceof Potion) {
                System.out.printf(Format.indent + "· %s [%d]\n", i.name, i.num);
                System.out.printf(Format.indent + "  %s \n", i.desc);
                noPotion = false;
            }
        }
        if (noPotion) {
            Format.printText("[Kein einziger Trank]");
        }
        Format.printMenuFooter();
    }
    public static void showStatus() {
        Format.printMenuHeader("Status");
        System.out.printf(Format.indent + "Maleficarius: \t%d/%d MP \n", mp, mpMax);
        System.out.printf(Format.indent + "Hexenmeister der Stufe %d \n", level);
        System.out.printf(Format.indent + "Zaubermacht: %d \n", spellpower);
        Format.printMenuDivider("-");
        boolean noDemon = true;
        for (Demon i : team) {
            System.out.printf(Format.indent + "%s: \t%d/%d HP \n", i.name, i.hp, i.hpMax);
            noDemon = false;
        }
        if (noDemon) {
            Format.printText("Keine Dämonen gebunden");
        }
        Format.printMenuDivider("-");
        boolean noPotion = true;
        for (Item i : inventory) {
            if (i instanceof Potion) {
                System.out.printf(Format.indent + "· %s [%d]\n", i.name, i.num);
                noPotion = false;
            }
        }
        if (noPotion) {
            Format.printText("Keine Tränke in Besitz");
        }
        Format.printMenuFooter();
    }

    public static boolean levelUp() {
        level++;
        boolean alreadyMax = false;

        switch (level) {
            case 1: mpMax = 50; spellpower = 10; break;
            case 2: mpMax = 65; mp = mpMax; spellpower = 13; break;
            case 3: mpMax = 80; mp = mpMax; spellpower = 16; break;
            case 4: mpMax = 100; mp = mpMax; spellpower = 20; break;
            case 5: mpMax = 125; mp = mpMax; spellpower = 25; break;
            default: level = 5; mpMax = 125; spellpower = 25; alreadyMax = true; break;
        }

        for (Demon d : team) {
            d.toPlayerLevel();
        }

        if (alreadyMax) {
            Format.printText("Maleficarius kann nicht mehr stärker werden.");
        } else {
            Format.printText("Maleficarius und seine Dämonen steigen auf Stufe " + level + " auf.");
        }
        return !alreadyMax;
    }
    public static void setLevel(int level) {
        switch (level) {
            case 1: mpMax = 50; spellpower = 10; break;
            case 2: mpMax = 65; mp = mpMax; spellpower = 13; break;
            case 3: mpMax = 80; mp = mpMax; spellpower = 16; break;
            case 4: mpMax = 100; mp = mpMax; spellpower = 20; break;
            case 5: mpMax = 125; mp = mpMax; spellpower = 25; break;
            default: System.out.println("ERROR: Spielerstufe nicht erkannt."); mpMax = 50; spellpower = 10; break;
        }
        for (Demon demon : team) {
            demon.toPlayerLevel();
        }
    }

    public static boolean applyMpCost(int mpCost) {
        if (mp - mpCost >= 0) {
            mp -= mpCost;
            return true;
        } else {
            return false;
        }
    }

}
