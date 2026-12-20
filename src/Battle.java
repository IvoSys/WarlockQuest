import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;


public class Battle {

    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    static Demon demon;
    static Encounter encounter;
    static ArrayList<Enemy> enemyTeam;

    static boolean isPlayerTurn;
    static boolean malActed;
    static int counter;

    static int pick;
    static int pickedTarget;
    static boolean inputValid = false;

    static boolean hit;
    static boolean counterAtk;

    public static void fight() {
        sc.useDelimiter("\\R");

        encounter = Player.room.encounter;
        enemyTeam = encounter.enemyTeam;

        encounterIntro();
        ifNoDemons();
        forceSummon();
        do {                                                        // Äußerer Battle Loop – wiederholt nach Prüfung auf Niederlage
            //initiative();                                         // Dämon doch immer beginnen lassen?
            isPlayerTurn = true;

            //SPIELERZUG
            do {                                                    // Innerer Battle Loop – wiederholt nach Gegner-Zug, solange Dämon nicht K.O.
                malActed = false;
                while (isPlayerTurn) {
                    battleMenu();
                    try {
                        pick = sc.nextInt();
                        switch (pick) {
                            case 1: DemonSingleAttack();break;
                            case 2: DemonAoeAttack();break;
                            case 3: DemonSelfBuff(); break;
                            case 4: castSpell();break;
                            case 5: switchDemon(); break;
                            default: Format.printText("Ungültige Eingabe. Wähle eine Zahl zwischen 1 und 5."); System.out.println(); break;
                        }
                    } catch (InputMismatchException e) {
                        Format.printText("Ungültige Eingabe. Gib eine Ziffer ein.");
                        System.out.println();
                        sc.next();
                    }
                    if (demon.ko) {                                 // Falls Dämon durch eigene Aktion KO, Effekte auflösen
                        endRoundEffectsDemon();
                        endLifelines();
                    }
                    checkVictory();                                 // Spieler hat Aktion ausgeführt, Prüfung auf Sieg, Flüche bei toten Gegnern aufösen
                    if (demon.ko && !encounter.beaten)              // Falls Dämon durch eigene Aktion KO und Kampf nicht gleichzeitig gewonnen, auf Niederlage prüfen
                        checkDefeat();
                }                                                   // Ende Spielerzug
                endRoundEffectsDemon();                             // Effekte für diese Runde auflösen

                //GEGNERZUG
                while (!isPlayerTurn && !encounter.beaten) {
                    if (encounter.nameIsPlural) {
                        Format.printText(encounter.teamName + " sind am Zug:");
                        System.out.println();
                    }
                    else {
                        Format.printText(encounter.teamName + " ist am Zug:");
                        System.out.println();
                        }
                    for (Enemy e : enemyTeam) {
                        if (e.lifelined)                                        // Vor Aktion Zaubereffekte abhandeln, könnten dmg verursachen
                            BuildItems.lifeline.tick(e);
                        if (e.doomed)
                            BuildItems.doom.tick(e);
                        if (e.carriesVSeed)
                            BuildItems.viciousSeed.tick(e);
                        if (e.inIronMaiden)
                            BuildItems.ironMaiden.tick(e);
                        hit = false;                                            // Wird true, wenn Gegner trifft
                        if (!e.ko) {                                            // Aktion
                            switch (e) {
                                case Guard ignored -> guardTurn(e);
                                case Watchdog ignored -> watchdogTurn(e);
                                case Soldier ignored -> soldierTurn(e);
                                case Archer ignored -> archerTurn(e);
                                case Apprentice ignored -> apprenticeTurn(e);
                                case Novice ignored -> noviceTurn(e);
                                case Knight ignored -> knightTurn(e);
                                case Ranger ignored -> rangerTurn(e);
                                case Mage ignored -> mageTurn(e);
                                case Cleric ignored -> clericTurn(e);
                                case Boss01 ignored -> boss01Turn(e);
                                case Boss02 ignored -> boss02Turn(e);
                                case Boss03 ignored -> boss03Turn(e);
                                default -> defaultTurn(e);
                            }
                        }                                               // Ende Aktion einzelner Gegner
                        if (demon.ko) {                                 // Wenn Dämon besiegt, Effekte auflösen.
                            endRoundEffectsDemon();
                            endLifelines();
                        }
                        if (!e.ko)                                      // Keine Bestätigung nötig, wenn Aktion eines besiegten Gegners ausgefallen
                            WarlockQuest.enterToContinue();
                    }                                               // Ende Aktion Gegnerteam
                    endRoundEffectsEnemies();
                    checkVictory();                                 // Check Victory nach Gegnerzug, falls letzter Gegner durch DOT besiegt
                    isPlayerTurn = true;
                }
            } while (!demon.ko);                                    // Ende innerer Battle-Loop. Wiederholt, solange Dämon am Leben
            checkDefeat();                                          // Dämon besiegt, Prüfung auf Niederlage
            forceSummon();                                          // Spieler nicht besiegt, neuen Dämon beschwören
        } while (!encounter.beaten);                                // Solange Kampf nicht gewonnen, wieder nach oben
        battleWon();                                                // Kampf gewonnen
    }



    // METHODEN

    // Start
    public static void encounterIntro(){
        System.out.println();
        System.out.println();
        Format.printText(encounter.intro);
        System.out.println();

        if (encounter.nameIsPlural)
            Format.printText(encounter.teamName + " greifen an:");
        else
            Format.printText(encounter.teamName + " greift an:");
        for (Enemy e : enemyTeam) {
            printEntity(e.name, e.hp, e.hpMax);
            System.out.println();
        }
        WarlockQuest.enterToContinue();
    }
    public static void ifNoDemons(){
        if (Player.team.isEmpty()){
            Format.printText("Maleficarius besitzt keine Dämonen.");
            Format.printText("Dies ist dein Ende.");
            System.out.println();
            ASCII.BattleLost();
            System.exit(0);
        }
    }
    public static void forceSummon(){
        sc.useDelimiter("\\R");
        int counter = 1;
        int pick;
        boolean inputValid = false;

        Format.printText("Wähle einen Dämon zum Beschwören:");
        for (Demon d : Player.team) {
            System.out.printf(Format.INDENT + "[%d] %-16s", counter, d.name);
            if (d.ko) {
                System.out.println(">> BESIEGT <<");
            }
            else {
                System.out.printf(" (%d/%d HP) \n", d.hp, d.hpMax);
            }
            counter++;
        }
        while (!inputValid) {
            try {
                System.out.print(Format.INDENT + "> ");
                pick = sc.nextInt();
                if (pick < 1 || pick > Player.team.size()) {
                    System.out.printf(Format.INDENT + "Ungültige Eingabe. Wähle eine Zahl zwischen 1 und %d. \n", Player.team.size());
                } else if (Player.team.get(pick - 1).ko) {
                    System.out.printf(Format.INDENT + "%s wurde bereits besiegt, beschwöre einen anderen Dämon. \n", Player.team.get(pick - 1).name);
                } else {
                    Demon.summon(pick - 1);
                    inputValid = true;
                }
            } catch (InputMismatchException e) {
                Format.printText("Ungültige Eingabe. Gib eine Ziffer ein.");
                sc.next();
            }
        }
    }
    public static void initiative(){
        int sumDex = 0;
        for (Enemy e : Battle.enemyTeam)
            sumDex += e.dex;
        int enemyTeamDex = sumDex / enemyTeam.size();
        int initEnemies = rnd.nextInt(20) + enemyTeamDex;
        int initDemon = rnd.nextInt(20) + demon.dex;

        if (initDemon >= initEnemies) {
            isPlayerTurn = true;
            Format.printText(demon.name + " beginnt.");
        } else {
            isPlayerTurn = false;
            if (encounter.nameIsPlural)
                Format.printText(encounter.teamName + " beginnen.");
            else
                Format.printText(encounter.teamName + " beginnt.");
        }
        WarlockQuest.enterToContinue();
    }

    // Anzeige
    public static void battleMenu(){
        Format.printText("Maleficarius ist am Zug:");
        System.out.println();
        Format.printText(encounter.teamName.toUpperCase());
        for (Enemy e : enemyTeam) {
            if (!e.ko) {
                printEntity(e.name, e.hp, e.hpMax);
            } else {
                System.out.printf(Format.INDENT + "%-20s >> BESIEGT <<", e.name);
            }
            if (e.lifelined)
                System.out.printf(" – Lebenslinie (%d)", e.counterlifeline);
            if (e.carriesVSeed)
                System.out.printf(" – Üble Saat (%d)", e.counterVSeed);
            if (e.doomed)
                System.out.printf(" – Untergang (%d)", e.counterDoom);
            if (e.soulGrabbed)
                System.out.println(" – Seelendieb (1)");
            System.out.println();
        }
        Format.printMenuDivider("^");
        printEntity(demon.name.toUpperCase(), demon.hp, demon.hpMax);
        System.out.println();
        if (demon.savage)
            Format.printText("(wütend)");
        System.out.printf(Format.INDENT + "[1] %-16s ", demon.attackName);
        if (demon == BuildItems.dem01 && BuildItems.dem01.roar > 0)
            System.out.printf("(+%d)\n", BuildItems.dem01.roar);
        else
            System.out.println();
        if (demon == BuildItems.dem02 && BuildItems.dem02.isBlazing)
            Format.printText("[2] " + BuildItems.dem02.aoeAttackNameBlazing);
        else
            Format.printText("[2] " + demon.aoeAttackName);
        Format.printText("[3] " + demon.selfBuffName);
        if (!malActed) {
            Format.printMenuDivider("-");
            System.out.printf(Format.INDENT + "[4] Zauber           (%d/%d MP)\n", Player.mp, Player.mpMax);
            Format.printText("[5] Beschwören");

        }
        System.out.print(Format.INDENT + "> ");
    }
    public static void printEnemies(){
        counter = 1;
        for (Enemy e : enemyTeam) {
            System.out.printf(Format.INDENT + "[%d] %-20s", counter, e.name);
            counter++;
            if (!e.ko)
                System.out.printf(" (%d/%d HP)", e.hp, e.hpMax);
            else
                System.out.print(" >> BESIEGT <<");
            if (e.lifelined)
                System.out.printf(" – Lebenslinie (%d)", e.counterlifeline);
            if (e.carriesVSeed)
                System.out.printf(" – Üble Saat (%d)", e.counterVSeed);
            if (e.doomed)
                System.out.printf(" – Untergang (%d)", e.counterDoom);
            if (e.soulGrabbed)
                System.out.println(" – Seelendieb (1)");
            System.out.println();
        }
    }
    static void printEntity(String name, int hp, int hpMax) {
        System.out.printf(Format.INDENT + "%-20s (%d/%d HP)", name, hp, hpMax);
    }
    public static void printSpellbook() {
        boolean empty = true;
        counter = 1;
        Format.printMenuHeader("Zauberbuch");
        for (Spell s : Player.spellbook) {
            System.out.printf(Format.INDENT + "[%d] %-13s (%d Mana", counter, s.name, s.mpCost);
            if (s.aoe)
                System.out.print(", Flächenwirkung");
            if (s.dur != 0)
                System.out.printf(", %d Runden", s.dur);
            System.out.println(")");
            counter++;
            empty = false;
        }
        if (empty) {
            Format.printText("Du beherrschst noch keinen Zauber.");
        }
        Format.printText("Wähle einen Zauber. (Zurück: 0)");
    }
    public static void printDemons() {
        counter = 1;
        Format.printMenuHeader("Dämonen");
        for (Demon d : Player.team) {
            System.out.printf(Format.INDENT + "[%d] %-16s", counter, d.name);
            if (d.ko) {
                System.out.println(">> BESIEGT <<");
            } else {
                System.out.printf(" (%d/%d HP) \n", d.hp, d.hpMax);
            }
            counter++;
        }
        Format.printText("Wähle einen Dämon. (Zurück: 0)");
    }

    // Dämon-Aktionen
    public static void DemonSingleAttack(){
        sc.useDelimiter("\\R");
        printEnemies();
        inputValid = false;
        while (!inputValid) {
            Format.printText("Wähle ein Ziel. (Zurück: 0)");
            try {
                System.out.print(Format.INDENT + "> ");
                pickedTarget = sc.nextInt();
                if (pickedTarget < 0 || pickedTarget > enemyTeam.size()) {
                    System.out.printf(Format.INDENT + "Ungültige Eingabe. Wähle eine Zahl zwischen 1 und %d oder die 0. \n", enemyTeam.size());
                } else if (pickedTarget == 0) {
                    break;
                } else if (enemyTeam.get(pickedTarget - 1).ko) {
                    System.out.printf(Format.INDENT + "%s wurde bereits besiegt, wähle einen anderen Gegner. \n", enemyTeam.get(pickedTarget - 1).name);
                } else {
                    enemyTeam.get(pickedTarget - 1).applyDmgEvade(demon.attack());
                    inputValid = true;
                    isPlayerTurn = false;
                    if (counterAtk) {
                        demon.applyDmgEvade(enemyTeam.get(pickedTarget - 1).attack());
                        counterAtk = false;
                    }
                    WarlockQuest.enterToContinue();
                }
            } catch (InputMismatchException e) {
                Format.printText("Ungültige Eingabe. Gib eine Ziffer ein.");
                sc.next();
            }
        }
    }
    public static void DemonAoeAttack(){
        sc.useDelimiter("\\R");
        Format.printText(demon.aoeAttackBattleDesc);
        for (Enemy e : enemyTeam)
            if (!e.ko) {
                e.applyDmgEvade(demon.aoeAttack());
                if (counterAtk) {
                    demon.applyDmgEvade(e.attack());
                    counterAtk = false;
                }
            }
        isPlayerTurn = false;
        WarlockQuest.enterToContinue();
    }
    public static void DemonSelfBuff(){
        sc.useDelimiter("\\R");
        demon.selfBuff();
        isPlayerTurn = false;
        WarlockQuest.enterToContinue();
    }

    // Mal-Aktionen
    public static void castSpell(){
        if (!malActed) {
            printSpellbook();
            inputValid = false;
            while (!inputValid) {
                try {
                    System.out.print(Format.INDENT + "> ");
                    pick = sc.nextInt();
                    if (pick == 0) {
                        break;
                    }
                } catch (InputMismatchException e) {
                    Format.printText("Ungültige Eingabe. Gib eine Ziffer ein.");
                    sc.next();
                }
                Spell pickedSpell = Player.spellbook.get(pick - 1); // Zielauswahl Zauber
                if (!pickedSpell.aoe && !pickedSpell.onDemon) { // Wenn Zauber auf einzelnen Gegner
                    printEnemies();
                    pickSpellTarget(pickedSpell);
                } else {        // Wenn kein Ziel gewählt werden muss
                    pickedSpell.cast();
                    malActed = true;
                    inputValid = true;
                    WarlockQuest.enterToContinue();
                }
            }
        } else {
            Format.printText("Maleficarius hat diese Runde schon gehandelt.");
            WarlockQuest.enterToContinue();
        }
    }
    public static void pickSpellTarget(Spell pickedSpell){
        sc.useDelimiter("\\R");
        inputValid = false;
        while (!inputValid) {
            Format.printText("Wähle ein Ziel. (Zurück: 0)");
            try {
                System.out.print(Format.INDENT + "> ");
                pickedTarget = sc.nextInt();
                if (pickedTarget < 0 || pickedTarget > enemyTeam.size()) {
                    System.out.printf(Format.INDENT + "Ungültige Eingabe. Wähle eine Zahl zwischen 1 und %d oder die 0. \n", enemyTeam.size());
                } else if (pickedTarget == 0) {
                    break;
                }
                pickedSpell.cast(pickedTarget - 1);
                inputValid = true;
                malActed = true;
                WarlockQuest.enterToContinue();
            } catch (InputMismatchException e) {
                Format.printText("Ungültige Eingabe. Gib eine Ziffer ein.");
                sc.next();
            }
        }
    }
    public static void switchDemon(){
        sc.useDelimiter("\\R");
        if (!malActed) {
            printDemons();
            inputValid = false;
            while (!inputValid) {
                try {
                    System.out.print(Format.INDENT + "> ");
                    pick = sc.nextInt();
                    if (pick == 0) {
                        break;
                    } else if (pick < 0 || pick > Player.team.size()) {
                        System.out.printf(Format.INDENT + "Ungültige Eingabe. Wähle eine Zahl zwischen 1 und %d oder die 0. \n", Player.team.size());
                    } else if (Player.team.get(pick - 1).ko) {
                        System.out.printf(Format.INDENT + "%s wurde bereits besiegt, beschwöre einen anderen Dämon. \n", Player.team.get(pick - 1).name);
                    } else {
                        endRoundEffectsDemon();
                        endLifelines();
                        Demon.summon(pick - 1);
                        inputValid = true;
                        isPlayerTurn = false;
                        WarlockQuest.enterToContinue();
                    }
                } catch (InputMismatchException e) {
                    Format.printText("Ungültige Eingabe. Gib eine Ziffer ein.");
                    sc.next();
                }
            }
        } else {
            Format.printText("Maleficarius hat diese Runde schon gehandelt.");
            WarlockQuest.enterToContinue();
        }
    }

    // Effekte beenden
    public static void endRoundEffectsDemon(){
        demon.savage = false;
    }
    public static void endRoundEffectsEnemies(){
        for (Enemy e : enemyTeam) {
            if (e.soulGrabbed) {
                e.soulGrabbed = false;
                System.out.printf(Format.INDENT + "Das Band zwischen Maleficarius und %s erlischt. \n", e.name);
            }
        }
    }
    public static void endLifelines(){
        for (Enemy e : enemyTeam) {
            if (e.lifelined) {
                e.lifelined = false;
                System.out.printf(Format.INDENT + "Die Lebenslinie zwischen %s und %s reißt. \n", e.name, demon.name);
            }
        }
    }

    // Ende
    public static void checkDefeat(){
        Player.counterKO = 0;
        for (Demon d : Player.team) {
            if (d.ko)
                Player.counterKO++;
        }
        if (Player.counterKO >= Player.team.size()) {
            System.out.println();
            Format.printText("Maleficarius hat keine kampffähigen Dämonen mehr.");
            Format.printText("Dies ist sein Ende.");
            System.out.println();
            ASCII.BattleLost();
            System.exit(0);
        }
    }
    public static void checkVictory(){
        encounter.counterKO = 0;
        for (Enemy e : enemyTeam) {
            if (e.ko) {
                encounter.counterKO++;
                e.die();
            }
        }
        if (encounter.counterKO >= enemyTeam.size()) {
            encounter.beaten = true;
            battleWon();
        }
    }
    public static void battleWon(){
        ASCII.BattleWon();
        System.out.println();
        if (encounter.nameIsPlural)
            Format.printText(encounter.teamName + " wurden besiegt!");
        else
            Format.printText(encounter.teamName + " wurde besiegt!");
        Player.room.encounterBeaten = true;
        WarlockQuest.enterToContinue();
        System.out.println();
        Format.printText(Player.room.encounter.outro);
        System.out.println();
        if (Player.room.encounter.rewardItem1 != null) {
            Item.obtain(Player.room.encounter.rewardItem1);
            Player.room.encounter.rewardItem1 = null;
        }
        if (Player.room.encounter.rewardItem2 != null) {
            Item.obtain(Player.room.encounter.rewardItem2);
            Player.room.encounter.rewardItem2 = null;
        }
        System.out.println();
        if (Player.room.descPostBattle != null) {
            Player.room.desc = Player.room.descPostBattle;
        }
        for (Demon d : Player.team) {
            d.ko = false;
            if (d.hp == 0) {
                d.hp = 1;
            }
        }

        if (encounter == BuildEncounters.encMess022) {                                 // Sieg in diesem Encounter löst weitere Ereignisse aus
            BuildCastle.dorm002.desc = BuildCastle.dorm002.descB;
            BuildCastle.dorm012.desc = BuildCastle.dorm012.descB;
        } else if (encounter == BuildEncounters.encOffice010) {
            BuildCastle.bath020.desc = BuildCastle.bath020.descB;
            BuildCastle.ante001.encounter = BuildEncounters.encAnte001;
            BuildCastle.pantry011.encounter = BuildEncounters.encPantry011;
            BuildCastle.dorm012.encounter = BuildEncounters.encDorm012;
            BuildCastle.dungeon000.desc = BuildCastle.dungeon000.descB;
            BuildCastle.dungeon000.daimon = BuildCastle.dungeon000.daimonB;
        } else if (encounter == BuildEncounters.encPantry011) {                         // Seelendieb in zwei Encountern erhältlich,
            BuildEncounters.encDorm012.rewardItem2 = BuildItems.alche201;               // wenn in einem davon erhalten, in anderem austauschen.
        } else if (encounter == BuildEncounters.encDorm012) {
            BuildEncounters.encPantry011.rewardItem2 = BuildItems.alche201;
        }

        WarlockQuest.gameLoop();
    }

    //Gegner-Aktionen
    public static void guardTurn(Enemy e) {
        if ((e.hp <= e.hpMax * 0.5f) && (e.potions > 0)) {
            e.drinkPotion();
        } else if (!demon.ko) {
            demon.applyDmgEvade(e.attack());
        }
    }          // Wache
    public static void watchdogTurn(Enemy e) {
            if (!Battle.demon.ko) {
                if (!e.bitesOn) {
                    hit = demon.applyDmgEvade(e.attack());
                    if (hit) {
                        e.bitesOn = true;
                        System.out.println(e.name + " beißt sich fest.");
                    }
                } else {
                    System.out.printf(Format.INDENT + "%s hat sich in %s festgebissen und trifft automatisch. \n", e.name, demon.name);
                    demon.applyDmg(e.attack());
                }
            }
    }       // Hund
    public static void soldierTurn(Enemy e) {
        if ((e.hp <= e.hpMax * 0.5f) && (e.potions > 0)) {
            e.drinkPotion();
        } else if (!demon.ko){
            demon.applyDmgEvade(e.attack());
        }
    }        // Soldat
    public static void archerTurn(Enemy e) {
        if ((e.hp <= e.hpMax * 0.5f) && (e.potions > 0)) {
            e.drinkPotion();
        } else if (!demon.ko){
            demon.applyDmgEvade(e.attack());
        }
    }         // Schütze
    public static void apprenticeTurn(Enemy e) {

    }        // Zauberlehrling
    public static void noviceTurn(Enemy e) {
        e.battlecry();
        Enemy toHeal = null;
        if (e.casts > 0) {
            for (Enemy f : enemyTeam) {
                if (toHeal == null) {
                    if (!f.ko && f.hp <= f.hpMax * 0.6f)
                        toHeal = f;
                } else if (!f.ko && f.hp < toHeal.hp) {
                    toHeal = f;
                }
            }
            if (toHeal != null) {
                toHeal.applyHeal(e.heal());
            } else if (!demon.ko) {
                demon.applyDmgEvade(e.attack());
            }
        } else if (!demon.ko) {
            demon.applyDmgEvade(e.attack());
        }

    }         // Novize
    public static void knightTurn(Enemy e) {
        if ((e.hp <= e.hpMax * 0.5f) && (e.potions > 0)) {
            e.drinkPotion();
        } else if (!demon.ko){
            demon.applyDmgEvade(e.attack());
        }
    }         // Ritter
    public static void rangerTurn(Enemy e) {

    }            // Agent
    public static void mageTurn(Enemy e) {

    }              // Magier
    public static void clericTurn(Enemy e) {

    }            // Kleriker
    public static void boss01Turn(Enemy e) {
        if (!demon.ko){
            if (e.hp >= e.hpMax/3) {
                e.battlecry();
                Format.printText("Ingnis' Glanz erleuchtet den Raum, als Beatrix angreift:");
                demon.applyDmgEvade(e.attack());
            } else {
                e.battlecryEnraged();
                Format.printText("Schatten tanzen an den Wänden, als Beatrix ihr strahlendes Schwert schwingt:");
                demon.applyDmgEvade(e.attack());
                WarlockQuest.enterToContinue();
                Format.printText("In wütender Verzweiflung greift Beatrix erneut an: ");
                demon.applyDmgEvade(e.attack());
            }
        }
    }         // Boss 1 – Beatrix
    public static void boss02Turn(Enemy e) {

    }            // Boss 2 – Magier? Anderer Dämon?
    public static void boss03Turn(Enemy e) {

    }            // Boss 3 – König?
    public static void defaultTurn(Enemy e) {
        System.out.println("DEBUG: " + e.name + " nutzt defaultTurn().");
        demon.applyDmgEvade(e.attack());
        /* Aktion auswürfeln: Gegner-Attribut "int num" kennzeichnet Anzahl seiner Aktionen, "pick = rnd(bound: num)" lässt im richtigen Bereich würfeln:
        else if (pick == 1) {
                e.ability1();
            } else if (pick == 2) {
                e.ability2();
            } else if (pick == 3) {
                e.ability3();
            } else
                System.out.println("DEBUG: Fehler beim Auswürfeln der Gegneraktion."); */ // Alternative: Aktion auswürfeln
    }        // Standardzug als Fallback





}




