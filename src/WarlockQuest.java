import java.util.Scanner;

public class WarlockQuest {

    static String version = "v0.5.13";

    static boolean loopMainMenu = true;

    static Scanner sc = new Scanner(System.in);
    static String input;
    static String[] inputSplit;

    static void main(String[] args){

        BuildCastle.addLoot();
        BuildCastle.addRoomObjects();
        BuildCastle.buildCastle();
        BuildItems.giveStartItems();

        ASCII.title();

        //battleTest();              // Aktivieren, um Kampfsystem zu testen. Einmal "g.w" für Encounter.
        //startInRoom(0, 0, 1);      // Aktivieren, um direkt in Raum ZYX zu beginnen

        mainMenu();

        Intro.intro();
        Daimon.intro();
        Daimon.intro2();
        Intro.needHelp();

        gameLoop();
    }

    // GAME LOOP
    public static void gameLoop(){
        while (true){
            whereAmI();
            callToAction();
            if (!input.contains(".")) {
                switch (input) {
                    case "daimon":
                    case "d": Daimon.speak(); break;
                    case "ansprechen":
                    case "a": Dialogue.speak(); break;
                    case "items":
                    case "i": Player.showInv(); break;
                    case "status":
                    case "s": Player.showStatus(); break;
                    case "zauber":
                    case "z": Player.showSpells(); break;
                    case "raum":
                    case "r": Room.describe(); break;
                    case "codex":
                    case "c": Player.showDemons(); break;
                    case "hilfe":
                    case "h": Tutorials.help(); break;
                    case "kampf": Tutorials.helpBattle(); break;
                    case "info":
                    case "credits": info(); break;
                    case "tipp": Evocation.hint(); break;
                    case "laden":
                    case "load": Format.printText("Ladefunktion folgt in Kürze."); break;
                    case "save":
                    case "speichern": Format.printText("Speicherfunktion folgt in Kürze."); break;
                    case "ende": quit(); break;
                    case "nenn mir einen namen": Riddles.showName(); break;
                    case "stell mir ein rätsel": Riddles.nextRiddle(); break;
                    case "löse ein rätsel": Riddles.showAnswer(); break;
                    case "ich bin der geist, der stets verneint!": cheatAllDemsAndSpells(); break;
                    case "gamestate": checkGameState(); break;
                    default: Format.printText("Sprich deutlich!"); break;
                }
            } else {
                inputSplit = input.split("\\.", 3);
                switch (inputSplit[0]) {
                    case "gehe":
                    case "g": Player.move(inputSplit[1]); break;
                    case "betrachte":
                    case "beschreibe":
                    case "b": Player.examine(inputSplit[1]); break;
                    case "nimm":
                    case "nehme":
                    case "n": Player.loot(inputSplit[1]); break;
                    case "kombiniere":
                    case "k": Item.combine(inputSplit[1], inputSplit[2]); break;
                    case "verwende":
                    case "v": use(inputSplit); break;
                    default: Format.printText("Du redest wirr!"); break;
                }
            }
        }
    }

    public static void enterToContinue() {
        System.out.println();
        Format.printText("(Weiter mit Eingabetaste …)");
        System.out.print(Format.indent + "> ");
        try {
            do {
                System.in.read();
            } while(System.in.available() > 0);

        }
        catch(Exception e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    public static void mainMenu(){
        System.out.println();
        Format.printCentered("=====================");
        Format.printCentered("[1] Neues Spiel");
        Format.printCentered("[2] Spiel laden");
        Format.printCentered("[3]    Info    ");
        Format.printCentered("[0]   Beenden  ");
        Format.printCentered("=====================");
        while (loopMainMenu){
            System.out.println();
            Format.printCentered("Menüpunkt eingeben:");
            System.out.print(" ".repeat(Format.lineWidth/2 - 8));
            System.out.print("> ");
            input = sc.nextLine().toLowerCase().trim();
            System.out.println();
            switch (input) {
                case "1": loopMainMenu = false; break;
                case "2": loadDummy(); break;
                case "3": info(); break;
                case "0": quit(); break;
                default: Format.printCentered("Ungültige Eingabe."); break;
            }
        }

    }
    public static void loadDummy(){
        Format.printText("Funktion noch in Entwicklung. Neues Spiel wird gestartet.");
        System.out.println();
        loopMainMenu = false;
        WarlockQuest.enterToContinue();
    }
    public static void info(){
        Format.printLineFooter();
        Format.printText("WARLOCK QUEST " + version);
        System.out.println();
        Format.printText("Hexenmeister Maleficarius will aus dem Kerker ausbrechen und den König stürzen!");
        Format.printText("Ein Textadventure mit Dialogen, Rätseln, Kampfsystem, Alchemiesystem und mehr.");
        System.out.println();
        Format.printText("Erdacht und umgesetzt von Ivo Haarmann, handgetippt am Ammersee (2026/27).");
        //System.out.println();
        //System.out.println("Mit besonderem Dank an meine Trainer.");
        System.out.println();
        Format.printText("Herzlichen Dank an die Betatester für die wertvollen Rückmeldungen:");
        Format.printText("- Sebastian Bathiany");
        System.out.println();
        Format.printLineFooter();
    }
    public static void quit(){
        System.out.println();
        Format.printLineHeader("Auf Wiedersehen");
        System.out.println();
        System.exit(0);
    }
    public static void callToAction(){
        System.out.println();
        Format.printText("+++ Zeit zu handeln! +++");
        System.out.print(Format.indent);
        System.out.print("> ");
        input = sc.nextLine().toLowerCase().trim();
    }
    public static void whereAmI(){
        Player.room = BuildCastle.castle[Player.curZ][Player.curY][Player.curX];
        //if (Player.curZ >= 1)
        //demoFinished();
        if (Player.moved) {
            Room.describe();
            if (Player.room.encounter != null && !Player.room.encounterBeaten) {
                Battle.fight();
            }
            Player.moved = false;
        }
    }
    public static void use(String[] inputSplit){
        if (inputSplit[1].contains("trank") && !inputSplit[1].contains("gurt")) {
            Potion.drink(inputSplit[1]);
        } else if (inputSplit[1].contains("zauberschriftrolle ")) {
            Spell.learnOnUse(inputSplit[1]);
        } else if (inputSplit[1].contains(BuildItems.evoc01.name.toLowerCase()) ||
                inputSplit[1].contains(BuildItems.evoc02.name.toLowerCase()) ||
                inputSplit[1].contains(BuildItems.evoc03.name.toLowerCase())) {
            Player.examine(inputSplit[1]);
            System.out.println();
            Evocation.bind();
        } else if (inputSplit[1].contains("behälter")) {
            Item.unpack(inputSplit[1]);
        } else {
            Player.room.useItem(inputSplit[1]);
        }
    }
    public static void demoFinished(){
        ASCII.congrats();
        System.out.println("Die Demo von Warlock Quest endet hier – vielen Dank fürs Spielen!");
        System.out.println("Komm gerne für die Vollversion zurück, wenn sie fertig ist.");
        System.exit(0);
    }
    public static void battleTest(){
        Player.curZ = 2;
        Player.curY = 2;
        Player.curX = 2;
        Format.printText("Ich bin der Geist, der stets verneint!");
        cheatAllDemsAndSpells();
        System.out.println();
        gameLoop();
    }
    public static void startInRoom(int z, int y, int x){
        Player.curZ = z;
        Player.curY = y;
        Player.curX = x;
        System.out.printf("\nENTWICKLER-FEATURE: Du beginnst in Raum %d%d%d.\n", z, y, x);
        System.out.println();
        gameLoop();
    }
    public static void cheatAllDemsAndSpells() {
        for (Demon d : BuildItems.freeDem)
            if (!Player.team.contains(d))
                Player.team.add(d);
        for (Spell s : BuildItems.freeSpells)
            if (!Player.spellbook.contains(s))
                Player.spellbook.add(s);
        Format.printText("Und das mit Recht; denn alles was entsteht,");
        Format.printText("Ist wert, dass es zugrunde geht.");
    }
    public static void checkGameState(){
        System.out.println("ENTWICKLER-FEATURE:");
        System.out.println(GameState.capture());
    }

}