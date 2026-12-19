import java.util.Scanner;

public class WarlockQuest {

    static String version = "v0.5.10";

    static boolean loopMainMenu = true;

    static Scanner sc = new Scanner(System.in);
    static String input;
    static String[] inputSplit;

    static int fullWidth = 100;
    static int halfWidth = fullWidth / 2;

    static void main(String[] args){

        BuildCastle.addLoot();
        BuildCastle.addRoomObjects();
        BuildCastle.buildCastle();
        BuildItems.giveStartItems();

        ASCII.title();

        //battleTest();             // Aktivieren, um Kampfsystem zu testen. Einmal "g.w" für Encounter.
        //startInRoom(0, 2, 1);     // Aktivieren, um direkt in Raum ZYX zu beginnen

        //mainMenu();               // Zuschalten, sobald Speicherfunktion bereit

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
                    case "credits": credits(); break;
                    case "tipp": Evocation.hint(); break;
                    case "ende": quit(); break;
                    case "nenn mir einen namen": Riddles.showName(); break;
                    case "stell mir ein rätsel": Riddles.nextRiddle(); break;
                    case "löse ein rätsel": Riddles.showAnswer(); break;
                    case "ich bin der geist, der stets verneint!": Player.cheatAllDemsAndSpells(); break;
                    default: System.out.println("Sprich deutlich!"); break;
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
                    default: System.out.println("Du redest wirr!"); break;
                }
            }
        }
    }

    public static void mainMenu(){
        System.out.println();
        printCentered("=====================");
        printCentered("[1] Neues Spiel");
        printCentered("[2] Spiel laden");
        printCentered("[3] Mitwirkende");
        printCentered("[0]     Beenden");
        printCentered("=====================");
        while (loopMainMenu){
            System.out.println();
            System.out.print(" ".repeat(41));
            System.out.println("Menüpunkt wählen:");
            System.out.print(" ".repeat(41));
            System.out.print("> ");
            input = sc.nextLine().toLowerCase().trim();
            System.out.println();
            switch (input) {
                case "1": loopMainMenu = false; break;
                case "2":
                    System.out.println("Funktion noch in Entwicklung. Neues Spiel wird gestartet.");
                    loopMainMenu = false;
                    Story.enterToContinue();
                    break;
                case "3": credits(); break;
                case "0": quit(); break;
                default: printCentered("Ungültige Eingabe."); break;
            }
        }

    }

    public static void callToAction(){
        System.out.print("\n+++ Zeit zu handeln! +++ \n> ");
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

    public static void printHeader(String header){
        System.out.print("=".repeat(((halfWidth - header.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(header.toUpperCase());
        System.out.print(" ");
        System.out.print("=".repeat(((halfWidth - header.length()) / 2) - 1));
        if (header.length() % 2 != 0)
            System.out.print("=");
        System.out.println();
    }
    public static void printFullHeader(String header){
        System.out.print("=".repeat(((fullWidth - header.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(header.toUpperCase());
        System.out.print(" ");
        System.out.print("=".repeat(((fullWidth - header.length()) / 2) - 1));
        if (header.length() % 2 != 0)
            System.out.print("=");
        System.out.println();
    }
    public static void printSubHeader(String subHeader){
        System.out.print("-".repeat(((halfWidth - subHeader.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(subHeader.toUpperCase());
        System.out.print(" ");
        System.out.print("-".repeat(((halfWidth - subHeader.length()) / 2) - 1));
        if (subHeader.length() % 2 != 0)
            System.out.print("-");
        System.out.println();
    }
    public static void printDivider(String character){
        System.out.println(character.repeat(halfWidth));
    }
    public static void printFullDivider(String character){
        System.out.println(character.repeat(fullWidth));
    }
    public static void printFooter(){
        System.out.println("=".repeat(halfWidth));
    }
    public static void printFullFooter(){
        System.out.println("=".repeat(fullWidth));
    }
    public static void printCentered(String text){
        System.out.print(" ".repeat((fullWidth - text.length()) / 2));
        System.out.print(text);
        System.out.println();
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
            Evocation.bind();
        } else if (inputSplit[1].contains("behälter")) {
            Item.unpack(inputSplit[1]);
        } else {
            Player.room.useItem(inputSplit[1]);
        }
    }

    public static void credits(){
        printFullFooter();
        System.out.println("WARLOCK QUEST " + version);
        System.out.println("\nErdacht und umgesetzt von Ivo Haarmann, handgetippt am Ammersee, 2026/27.\n");
        //System.out.println("Mit besonderem Dank an meine Trainer.\n");
        System.out.println("Herzlichen Dank an die Betatester für die wertvollen Rückmeldungen:");
        System.out.println("- Sebastian Bathiany");
        System.out.println();
        printFullFooter();
    }

    public static void quit(){
        System.out.println("\n===================\nAUF WIEDERSEHEN");
        System.exit(0);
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
        System.out.println("\nIch bin der Geist, der stets verneint!");
        Player.cheatAllDemsAndSpells();
        gameLoop();
    }

    public static void startInRoom(int z, int y, int x){
        Player.curZ = z;
        Player.curY = y;
        Player.curX = x;
        System.out.printf("\nENTWICKLER-FEATURE: Du beginnst in Raum %d%d%d.\n", z, y, x);
        gameLoop();
    }

}