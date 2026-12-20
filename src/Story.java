import java.util.Random;
import java.util.Scanner;

public class Story {
    static Scanner sc = new Scanner(System.in);
    static String input = "0";

    static Random rnd = new Random();

    static int refuseViolence = 0;
    static String daimonDidNotUnderstand = "Was nuschelst du da in deinen Ziegenbart?";

    public static void inputLine() {
        System.out.print(Format.INDENT);
        System.out.print("> ");
        input = sc.nextLine().toLowerCase().trim();
    }
}

class Daimon extends Story {
    public static void speak() {
        if (Player.room.daimon != null)
            Format.printDaimon(Player.room.daimon);        // Daimon-Kommentar für diesen Raum

        // Methoden für bestimmte Räume
        if ((Player.room.id == -1) && (Player.room.reward != null))
            getKey000();                                                    // Zelle: Dialog zum Schlüsselholen
        if ((Player.room.id == 12) && (!Player.team.contains(BuildItems.dem01)))
            brainstorm012();                                                // Vorraum: Warnung vor Wachen
        if ((Player.room.id == 10))
            forAlfred010();                                                 // Offiziersstube
    }
    // region Daimon-Dialoge
    public static void intro() {
        Format.printText("DAIMON: \"Malefiz, alter Halunke, da hast du dir aber was eingebrockt!");
        Format.printText("Kein Wunder, dass ein Griesgram wie du irgendwann im Kerker endet.\"");
        System.out.println();
        Format.printText("Daimon, dein persönliches Teufelchen, erscheint in einer aufbrausenden Flamme, hockt sich betont lässig auf deine Schulter und spielt schelmisch mit seiner Schwanzspitze.");
        System.out.println();
        do {
            Format.printText("Wähle eine Antwort:");
            Format.printText("[1] Ich kann diesen Spitznamen nicht leiden.");
            Format.printText("[2] Diese Zelle ist furchtbar.");
            Format.printText("[3] Ich kann dich nicht ausstehen.");
            Format.printText("[4] Ich hasse den König.");
            Format.printText("[0] (Schweigen)");
            inputLine();
            switch (input) {
                case "1":
                    Format.printText("DAIMON: \"Und ich kann meinen richtigen Namen nicht leiden. Hat dich aber auch nicht interessiert. Im Gegenteil, der Herr Liebwerk muss natürlich ein Riesending darum aufziehen, mit Beschwörungsformel und allem.");
                    Format.printText("Tja.\"");
                    WarlockQuest.enterToContinue();
                    break;
                case "2":
                    Format.printDaimon("Dabei siehst du so aus, als hättest du lange bei deiner Mutter im Keller gewohnt.");
                    WarlockQuest.enterToContinue();
                    break;
                case "3":
                    Format.printDaimon("Ach, du kannst ja nicht mal dich selbst ausstehen.");
                    WarlockQuest.enterToContinue();
                    break;
                case "4":
                    Format.printDaimon("Ach, er dich auch. Aber mich mag er bestimmt – schau, die Gitterstäbe stehen gerade so weit auseinander, dass du nicht durchpasst, ich aber schon.");
                    WarlockQuest.enterToContinue();
                    break;
                case "0":
                    Format.printText("Eine Weile sitzt ihr schweigend da.");
                    WarlockQuest.enterToContinue();
                    Format.printText("Irgendwann wird Daimon auf deine Umhängetasche aufmerksam.");
                    break;
                default:
                    Format.printDaimon(daimonDidNotUnderstand); System.out.println();break;
            }
        } while (!input.equals("0"));
    }
    public static void intro2() {
        Format.printText("DAIMON: \"Ach schau, du hast ja noch deinen ganzen Kram dabei. Zauberbuch, Alchemiebeutel …");
        Format.printText("Nimmt man dem bösen Hexenmeister sowas nicht weg, bevor man ihn in den Kerker wirft?");
        System.out.println();
        do {
            Format.printText("Wähle eine Antwort:");
            Format.printText("[1] Sie haben die Seiten aus dem Zauberbuch gerissen.");
            Format.printText("[2] Sie haben meine Trankzutaten gestohlen.");
            Format.printText("[3] Sie haben den Codex infernalis verunstaltet!");
            Format.printText("[4] Ich muss ganz von vorne anfangen.");
            Format.printText("[0] (Schweigen)");
            inputLine();
            switch (input) {
                case "1":
                    Format.printText("In gespielter Bestürzung wirft sich Daimon einen Handrücken vor die Stirn.");
                    Format.printDaimon("Oh nein! Dabei dienen die Runen in den Formeln doch als Fokus, um die Magick zu kanalisieren. Selbst wenn du die Arcana aus dem Gedächtnis wüsstest, ließen sie sich ohne das Zauberbuch nicht adäquat katalysieren!");
                    WarlockQuest.enterToContinue();
                    Format.printDaimon("… so klingst du, Malibub. So klingst du.");
                    WarlockQuest.enterToContinue();
                    break;
                case "2":
                    Format.printText("DAIMON: \"Ugh, wer klaut denn Molchaugen und Spinnenbeine?! Wer, Mal, wer?");
                    Format.printText("Also abgesehen von Leuten, die sich Getränke daraus mixen. Wie du.\"");
                    WarlockQuest.enterToContinue();
                    break;
                case "3":
                    Format.printText("DAIMON: \"Und ausgerechnet meine Seite haben sie übersehen, so ein … Glück!");
                    Format.printText("Du kannst also keine gefährlichen Dämonen herbeirufen und bist wehrlos wie ein Säugling.\"");
                    WarlockQuest.enterToContinue();
                    Format.printText("DAIMON: \"Sieh mich nicht so an, ich bin nicht SO ein Dämon!");
                    Format.printText("Wenn du hier rauskommst und die Wachen dich erwischen, verarbeiten sie dich zu Hexerhack.\"");
                    WarlockQuest.enterToContinue();
                    break;
                case "4":
                    Format.printDaimon("Nicht gaaaanz von vorne, du hast doch mich, Maleficus! Lass uns ein paar Flüche lernen, Tinkturen brauen und Dämonen versklaven! Und dann stürzen wir den König und unterwerfen das Reich!");
                    WarlockQuest.enterToContinue();
                    Format.printDaimon("Also … gleich sobald du hier raus bist.");
                    WarlockQuest.enterToContinue();
                    break;
                case "0":
                    Format.printText("Wieder sitzt ihr schweigend da. Wie kommst du nun aus dieser Zelle heraus?");
                    System.out.println();
                    break;
                default:
                    Format.printDaimon(daimonDidNotUnderstand); System.out.println();break;
            }
        } while (!input.equals("0"));

    }
    public static void getKey000() {
        System.out.println();
        Format.printText("Maleficarius liegt etwas auf der Zunge:");
        Format.printText("[1] Sei einfach still.");
        Format.printText("[2] Was … bist du eigentlich?");
        Format.printText("[3] Kannst du dich durch die Gitterstäbe zwängen?");
        Format.printText("[4] Kannst du den Wärter mit Dämonenmagie in Brand stecken?");
        Format.printText("[0] (Lieber schweigen)");
        inputLine();
        switch (input) {
            case "1": Format.printText("DAIMON: \"Na klar, Chef!\""); break;
            case "2": Format.printText("DAIMON: \"Ein Teil von jener Kraft, die stets das Böse will und stets das Gute schafft.\""); break;
            case "3":
                Format.printText("DAIMON: \"Ach, auf einmal hast du's eilig und willst meine Hilfe, was?");
                Format.printText("Na gut, bin ja nicht so ein Sauertopf wie du …\"");
                System.out.println();
                Format.printText("Daimon schlüpft durch die Gitterstäbe und fingert den Schlüssel aus dem Gürtelring des Wärters, der dies mit verschlafenem Grunzen quittiert. Dann kehrt das Teufelchen \nzu dir zurück, dreht noch einmal um, verknotet dem Wärter die Schnürsenkel, huscht zurück in die Zelle und hält dir den Zellenschlüssel unter die Nase.");
                System.out.println();
                Format.printText("DAIMON: \"Da, nimm!\"");
                BuildCastle.jail000.loot.add(BuildCastle.jail000.reward);
                Player.room.reward = null;
                break;
            case "4": refuseViolence(); break;
            case "0": break;
            default: Format.printDaimon(daimonDidNotUnderstand); System.out.println(); break;
        }
    }
    public static void refuseViolence() {
        if (refuseViolence == 0) {
            refuseViolence++;
            Format.printDaimon("Ich bin nicht SO ein Dämon!");
        } else {
            refuseViolence++;
            System.out.print(Format.INDENT);
            System.out.printf("DAIMON: \"Ich sag's dir jetzt zum %d. Mal: Ich bin nicht SO ein Dämon!\" \n", refuseViolence);
        }
    }
    public static void solved000Comment() {
        Format.printText("DAIMON: \"Und jetzt lächle und sag brav danke.\"");
        System.out.println();
        Format.printText("Wähle eine Antwort:");
        Format.printText("[1] …");
        Format.printText("[2] … danke.");
        inputLine();
        switch (input) {
            case "1": Format.printText("DAIMON: \"Meh, was hab ich erwartet.\""); break;
            case "2": Format.printText("DAIMON: \"Na, das hat doch gar nicht weh getan!\""); break;
            default: Format.printDaimon(daimonDidNotUnderstand); System.out.println(); break;
        }
        System.out.println();
        Format.printText("Maleficarius kann aus der Zelle heraustreten und sich im Kerker frei bewegen.");
        Format.printText("Der Hexer sieht sich noch einmal um:");
        WarlockQuest.enterToContinue();
    }
    public static void brainstorm012() {
        System.out.println();
        Format.printText("Maleficarius liegt etwas auf der Zunge:");
        Format.printText("[1] Sei einfach still.");
        Format.printText("[2] Was … bist du eigentlich?");
        Format.printText("[3] Kannst du die Wachen mit deinen Dämonenklauen ist Stücke reißen?");
        Format.printText("[0] (Lieber schweigen)");
        inputLine();
        switch (input) {
            case "1":
                Format.printText("DAIMON: \"Na klar, Chef!\"");
                break;
            case "2":
                Format.printText("DAIMON: \"Ach Malefex, frag ich dich etwa, warum sie dich in den Kerker geworfen haben?\"");
                break;
            case "3":
                refuseViolence();
                break;
            case "0":
                break;
            default: Format.printDaimon(daimonDidNotUnderstand); System.out.println(); break;
        }
    }
    public static void forAlfred010() {
        Format.printText("Daimon spuckt auf Aufseher Ottos Leiche.");
        Format.printText("DAIMON: \"Das war für Alfred!\"");
        System.out.println();
        Format.printText("Wähle eine Antwort:");
        Format.printText("[1] … Alfred haben wir vorhin vermutlich selbst umgebracht.");
        Format.printText("[2] Der Mann hatte recht, Essiggurken und Käsebrot gehören zusammen.");
        Format.printText("[0] (Schweigen)");
        inputLine();
        switch (input) {
            case "1": Format.printText("DAIMON: \"Er hätte es sicher so gewollt, dass wir den Aufseher auch umlegen!\""); break;
            case "2":
                Format.printText("DAIMON: \"Ja ja, wie Leberwurst und Butter.\"");
                System.out.println();
                Format.printText("Wähle eine Antwort:");
                Format.printText("[1] Du bist wahrhaftig eine Kreatur aus der Hölle.");
                Format.printText("[2] Genau.");
                inputLine();
                switch (input) {
                    case "1": Format.printText("DAIMON: \"Und doch ist Leberwurst mit Butter eine irdische Erfindung. Die Teufel sind schon hier.\""); break;
                    case "2": Format.printText("DAIMON: \"Das war Sarkasmus, du Monstrum.\""); break;
                    default: Format.printDaimon(daimonDidNotUnderstand); System.out.println(); break;
                }
                break;
            case "0": Format.printText("DAIMON: \"Aber nett von dir, dass du ihm das Käsebrot WIRKLICH gemacht hast, obwohl das Ganze eh nur ein Trick war.\""); break;
            default: Format.printDaimon(daimonDidNotUnderstand); System.out.println(); break;
        }
    }
    // endregion
}

class Descriptions extends Story {
    //region Items mit langen Beschreibungen
    static String daimonDesc = """
            Dieses Teufelchen hat Maleficarius vor einer Weile an sich gebunden,
            nun nimmt es vornehmlich auf seiner Schulter Platz und erteilt unerbetene Ratschläge.
            Der Pakt zwingt Daimon, den Hexer zu unterstützen. 
            Nichts zwingt Daimon, angenehm zu sein.
            … Ob es so eine gute Idee war, diesen Plagegeist zu beschwören?""";

    static String malDesc = """
            Meister Maleficarius Liebwerk, der große Hexenmeister, Alchemist und Dämonologe,
            trägt eine bodenlange violette Robe, hohe Stiefel und eine Umhängetasche mit wichtigen
            Büchern und Utensilien. Seine schmalen Lippen werden von einem Ziegenbart eingerahmt.
            Maleficarius hält sich überwiegend in Kellern auf; nicht einmal dort lacht er.""";

    static String bookBlackArtsDesc = """
            Das Standardwerk über Hexerei, Alchemie und Dämonologie, verfasst von Meister Maleficarius Liebwerk:
            […] Zauber werden mittels Schriftrollen im Zauberbuch festgehalten und können dann bis zur geistigen Erschöpfung gewirkt werden.
            […] Tränke werden aus gleichfarbigen Ingredienzien gebraut und entfalten unvergleichliche Wirkungen, selbst bei Dämonen.
            […] Spricht man den wahren Namen eines Dämonen deutlich aus, zwingt man ihn in seinen Dienst. Doch Obacht, er wird dies nicht schätzen!""";
    // endregion
}

class Dialogue extends Story {
    public static void speak() {
        switch (Player.room.id) {
            case -1: dialogue000(); break;
            case 20: dialogue020(); break;
            default: Format.printText("Niemand da."); break;
            }
    }
    // region NPC-Dialoge

    public static void dialogue000() {
        Format.printText("DAIMON: \"Den solltest du lieber schlafen lassen.\"");
    }

    public static void dialogue020() {
        if (!Player.inv.contains(BuildItems.cheeseBread) && !Player.inv.contains(BuildItems.sandwich)) {
            Format.printText("STIMME HINTER DER TÜR: \"Alfred? ALFRED! Schleichst du da draußen herum?");
            System.out.println();
            Format.printText("Wähle eine Antwort:");
            Format.printText("[1] Nein.");
            Format.printText("[2] … ja?");
            Format.printText("[0] (Lieber schweigen)");
            inputLine();
            switch (input) {
                case "1": Format.printText("STIMME HINTER DER TÜR: \"Alfred, du Witzbold. Bring mir lieber mein abendliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
                case "2": Format.printText("STIMME HINTER DER TÜR: \"Was Alfred, bist du dir nicht mal deiner eigenen Identität sicher? Sei nicht so ein Waschlappen und bring mir mein abendliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
                case "0": Format.printText("STIMME HINTER DER TÜR: \"Alfred? Aaaaalfred!\""); Format.printText("Du entfernst dich."); break;
                default: Format.printText("STIMME HINTER DER TÜR: \"Alfred, mit dem Herumgedruckse wird das noch länger nichts mit der Beförderung. Sei nicht so ein Waschlappen und bring mir mein abendliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
            }
        }
        else if (Player.inv.contains(BuildItems.cheeseBread)) {
            Format.printText("STIMME HINTER DER TÜR: \"Alfred? Hast du endlich mein Käsebrot? Hast du's auch richtig gemacht?");
            System.out.println();
            Format.printText("Wähle eine Antwort:");
            Format.printText("[1] Nein.");
            Format.printText("[2] Einmal Käsebrot. Mit Käse. Und Brot. Was könnte man da falsch machen?");
            Format.printText("[0] (Lieber schweigen)");
            inputLine();
            switch (input) {
                case "1": Format.printText("STIMME HINTER DER TÜR: \"Dann mach mal hinne, Alfred!"); break;
                case "2": Format.printText("STIMME HINTER DER TÜR: \"Man könnte zum Beispiel die Essiggurke vergessen, Alfred. \nMan könnte sie sogar STÄNDIG vergessen, wie du, Alfred. \nDeshalb schiebst du nach sechs Monaten auch immer noch Wachdienst. \nUnd selbst den kriegst du nur, weil die Gefängniszellen von alleine zu bleiben, Alfred. \nUnd jetzt leg verdammt noch mal Essiggurke aufs Käsebrot!\"");
                    System.out.println(); Format.printDaimon("Uff, der ist ja fast so ein schlechter Chef wie du, Mal."); break;
                case "0": Format.printText("STIMME HINTER DER TÜR: \"Alfred? Aaaaalfred!\""); Format.printText("Du entfernst dich."); break;
                default: Format.printText("STIMME HINTER DER TÜR: \"Alfred, mit dem Herumgedruckse wird das noch länger nichts mit der Beförderung. \nSei nicht so ein Waschlappen und bring mir mein mittägliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
            }
        }

        else if (Player.inv.contains(BuildItems.sandwich)) {
            Format.printText("STIMME HINTER DER TÜR: \"Alfred? Hast du endlich mein Käsebrot? Hast du's auch richtig gemacht?");
            System.out.println();
            Format.printText("Wähle eine Antwort:");
            Format.printText("[1] Nein.");
            Format.printText("[2] Einmal Käsebrot mit Essiggurke für den Chef.");
            Format.printText("[0] (Lieber schweigen)");
            inputLine();
            switch (input) {
                case "1":
                    Format.printText("STIMME HINTER DER TÜR: \"Dann mach mal hinne, Alfred!");
                    break;
                case "2":
                    BuildCastle.bath020.south = true;
                    BuildCastle.bath020.daimon = BuildCastle.bath020.daimonSolved;
                    BuildCastle.bath020.descDoors = BuildCastle.bath020.descDoorsB;
                    Item.consume(BuildItems.sandwich);
                    Format.printText("STIMME HINTER DER TÜR: \"Wurde auch Zeit.\"");
                    Format.printText("Mit einem Klacken wird die Tür entriegelt, öffnet sich einen Spalt, eine Hand kommt hervor, greift sich das Käsebrot und zieht sich hinter die Tür zurück. Die Tür schließt sich wieder, doch das Schloss klickt nicht erneut.");
                    break;
                case "0":
                    Format.printText("STIMME HINTER DER TÜR: \"Alfred? Aaaaalfred!\"");
                    Format.printText("Du entfernst dich.");
                    break;
                default:
                    Format.printText("STIMME HINTER DER TÜR: \"Alfred, mit dem Herumgedruckse wird das noch länger nichts mit der Beförderung. Sei nicht so ein Waschlappen und bring mir mein mittägliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\"");
                    break;
            }
        }

    }

    // endregion
}

class Intro extends Story {
    // region Intro-Methoden
    public static void intro() {
        Format.printText("Dieses Mal ist der König zu weit gegangen!");
        Format.printText("Du, Maleficarius Liebwerk, der größte Hexenmeister, Alchemist und Dämonologe im Diesseits, sollst \"ethisch nicht mehr tragbar\" sein?! Lächerlich! Wo stünde dieses kümmerliche Reich schon ohne deine Forschung?");
        Format.printText("\"Aber Meister Liebwerk, Ihr lÄsTeRt DeR ScHöPfUnG GoTtEs!\". Pahh!");
        System.out.println();
        Format.printText("Und dann haben sie dich in den Kerker geworfen. Bauerntrampel ohne Ambition oder Vorstellungskraft! Es wird Zeit, den König über kleiner Flamme zu rösten!");
        System.out.println();
        Format.printText("Dein Kopf brodelt vor Wut. Erst einmal solltest du wieder zu klaren Gedanken kommen.");
        WarlockQuest.enterToContinue();
    }
    public static void needHelp() {
        Format.printText("Du hast dich etwas beruhigt. Also, wie ging das Ganze hier noch gleich?");
        Format.printText("Anleitung anzeigen? (j/n)");
        System.out.print(Format.INDENT);
        System.out.print("> ");

        input = sc.nextLine().toLowerCase().trim();
        if (input.contains("j")){
            Tutorials.help();
            WarlockQuest.enterToContinue();
        }
        Format.printText("Du siehst dich noch einmal um:");
        System.out.println();
    }
    // endregion
}

class Riddles extends Story {
    // region Rätsel Dämonen
    static String riddleDem01 = """
            Du blickst auf die Schriftrolle, da steht:
            
            Du hörst es hallen, das Gebrüll aus den Gängen.
            Wenn er dich in die Irre führt, findest du dann noch zurück?
            Schau hinab und suche den Pflasterstein, der vorher kam,
            ein Schritt nach dem anderen:
            ;ompzsitpd
            """;
    static String trueNameDem01 = "Minotauros";

    static String riddleDem02 = """
            Du blickst auf die Schriftrolle, das wellige Papier
            ist an den Rändern angesengt, und immer wieder wird
            der Text durch verbrannte Stellen unterbrochen:
            
            Gebor⬤n aus Feuer und Wüstenwind
            Deinem Willen ⬤eindlich gesinnt
            Ein Geist de⬤ Flammen, lod⬤rnder Zorn
            Sprich m⬤inen Namen, oder du bis⬤ verlor'n
            """;
    static String trueNameDem02 = "Efreet";

    static String riddleDem03 = """
            Du blickst auf die Schriftrolle, die Formel enthält nichts als einen tiefschwarzen Tintenklecks:
            
            ⠀⠀⠀⠀⠀⠀⠀         ⠀⠀⠀\u001B[30m\u001B[40m⢀⣀⣤⣤⣤⣤⣴⣤⣤⣄⡀\u001B[0m⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀\u001B[30m\u001B[40m⣀⣴⣾⠿⠛⠋⠉⠁⠀⠀⠀⠈⠙⠻⢷⣦⡀\u001B[0m⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀\u001B[30m\u001B[40m⣤⣾⡿⠋⠁⠀⣠⣶⣿⡿⢿⣷⣦⡀⠀⠀⠀⠙⠿⣦⣀\u001B[0m⠀⠀⠀⠀
                    ⠀⠀\u001B[30m\u001B[40m⢀⣴⣿⡿⠋⠀⠀⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⡆⠀⠀⠀⠀⢻⣿⣷⣶⣄\u001B[0m⠀
                    ⠀\u001B[30m\u001B[40m⣴⣿⣿⠋⠀⠀⠀⠀⠸⣿⣿Abaddon⣿⣿⡆⠀⠀⠐⡄⡌⢻⣿⣿⡷\u001B[0m
                    \u001B[30m\u001B[40m⢸⣿⣿⠃⢂⡋⠄⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⠏⠀⠀⠀⠀⢦⣷⣿⠿⠛⠁\u001B[0m
                    ⠀\u001B[30m\u001B[40m⠙⠿⢾⣤⡈⠙⠂⢤⢀⠀⠙⠿⢿⣿⣿⡿⠟⠁⠀⣀⣀⣤⣶⠟⠋⠁\u001B[0m⠀⠀⠀
                    ⠀⠀⠀⠀\u001B[30m\u001B[40m⠈⠙⠿⣾⣠⣆⣅⣀⣠⣄⣤⣴⣶⣾⣽⢿⠿⠟⠋\u001B[0m⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀\u001B[30m\u001B[40m⠉⠙⠛⠛⠙⠋⠉⠉\u001B[0m⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
            
            Du fühlst dich beobachtet.
            """;

    static String trueNameDem03 = "Abaddon";

    public static void showName() {
        String answer = "Dieser Dämon heißt: ";
        Format.printText("Wie nennt man den Dämon, dessen wahren Namen du suchst?");
        inputLine();
        if (input.contains("gehörnt"))
            Format.printText(answer + trueNameDem01);
        else if (input.contains("entflammt"))
            Format.printText(answer + trueNameDem02);
        else if (input.contains("abgründig"))
            Format.printText(answer + trueNameDem03);
        else
            Format.printText("Ein solcher Dämon wandelt nicht auf Erden.");
    }

    // endregion
    // region Worträtsel
    static int riddleCounter = 0;

    static String riddleText01 = "Was wird kürzer, je länger es wird?";
    static String riddleSolv01 = "Leben";
    static String riddleConf01 = "Genau, das Leben.";

    static String riddleText02 = "Was ist vor dem Waschen sauber und danach schmutzig?";
    static String riddleSolv02 = "Wasser";
    static String riddleConf02 = "Genau, das Wasser.";

    static String riddleText03 = "Welches Wort wird immer falsch geschrieben?";
    static String riddleSolv03 = "falsch";
    static String riddleConf03 = "Genau, das Wort \"falsch\".";

    static String riddleText04 = "Ich habe einen Hals, aber keinen Kopf. Ich habe einen Bauch, aber keine Beine. Was bin ich?";
    static String riddleSolv04 = "Flasche";
    static String riddleConf04 = "Genau, eine Flasche. Das hat meine Ex-Frau auch immer gesagt.";

    static String riddleText05 = "Was wird größer, je mehr man wegnimmt?";
    static String riddleSolv05 = "Loch";
    static String riddleConf05 = "Genau, ein Loch.";

    static String riddleWrongAnswer1 = "Hmm, nee.";
    static String riddleWrongAnswer2 = "Ne, das war's nicht.";
    static String riddleWrongAnswer3 = "Nein, nein.";
    static String riddleWrongAnswer4 = "Bestimmt nicht.";
    static String riddleWrongAnswer5 = "Das ging irgendwie anders.";

    static String[] riddleTexts = {riddleText01, riddleText02, riddleText03, riddleText04, riddleText05};
    static String[] riddleSolvs = {riddleSolv01, riddleSolv02, riddleSolv03, riddleSolv04, riddleSolv05};
    static String[] riddleConfs = {riddleConf01, riddleConf02, riddleConf03, riddleConf04, riddleConf05};
    static String[] riddleWrongs = {riddleWrongAnswer1, riddleWrongAnswer2, riddleWrongAnswer3, riddleWrongAnswer4, riddleWrongAnswer5};

    public static boolean riddle(int num){
        boolean solved = false;
        Format.printText(riddleTexts[num-1]);
        inputLine();
        if (input.toLowerCase().contains(riddleSolvs[num-1].toLowerCase())) {
            Format.printText(riddleConfs[num-1]);
            solved = true;
        } else {
            int numWrong = rnd.nextInt(riddleWrongs.length);
            Format.printText(riddleWrongs[numWrong]);
        }
        return solved;
    }

    public static void nextRiddle(){
        if (riddleCounter < riddleTexts.length) {
            Format.printText(riddleTexts[riddleCounter]);
            inputLine();
            if (input.toLowerCase().contains(riddleSolvs[riddleCounter].toLowerCase())) {
                Format.printText(riddleConfs[riddleCounter]);
                riddleCounter++;
            } else {
                int numWrong = rnd.nextInt(riddleWrongs.length);
                Format.printText(riddleWrongs[numWrong]);
            }
        }  else {
            Format.printText("Du hast schon alle Rätsel gelöst!");
        }
    }

    public static void showAnswer(){
        String answer = "Das ist natürlich: ";
        System.out.println("Wie lautet das Rätsel?");
        inputLine();
        if (input.contains(riddleText01.toLowerCase()))
            Format.printText(answer + riddleSolv01);
        else if (input.contains(riddleText02.toLowerCase()))
            Format.printText(answer + riddleSolv02);
        else if (input.contains(riddleText03.toLowerCase()))
            Format.printText(answer + riddleSolv03);
        else if (input.contains(riddleText04.toLowerCase()))
            Format.printText(answer + riddleSolv04);
        else if (input.contains(riddleText05.toLowerCase()))
            Format.printText(answer + riddleSolv05);
        else
            Format.printText("Keine Ahnung!");
    }

    // endregion
}

class Tutorials extends Story {

    public static void printRow(String cell1, String cell2, String cell3) {
        System.out.print(Format.INDENT);
        System.out.printf("%-19s| %-17s| %-47s\n", cell1, cell2, cell3);
    }

    // region Tutorial-Methoden
    public static void help() {
        System.out.println();
        Format.printLineHeader("Befehle");
        Format.printText("Wenn \"\033[1m+++ Zeit zu handeln! +++\033[0m\" angezeigt wird, nutze diese Befehle:");
        System.out.println();
        printRow("HANDLUNG", "EINGABE", "EFFEKT");
        Format.printLineDivider("-");
        printRow("Daimon fragen", "(D)aimon", "Fragt das Teufelchen auf deiner Schulter um Rat.");
        printRow("", "", "");
        printRow("Person ansprechen", "(A)nsprechen", "Beginnt ein Gespräch, wenn jemand anwesend ist.");
        printRow("", "", "");
        printRow("Status anzeigen", "(S)tatus", "Zeigt Stand von Lebenspunkten (HP) und Mana (MP).");
        printRow("Zauberbuch", "(Z)auber", "Listet die erlernten Zauber auf.");
        printRow("Codex infernalis", "(C)odex", "Öffnet das Nachschlagewerk zu deinen Dämonen.");
        printRow("Inventar zeigen", "(I)tems", "Zeigt an, welche Gegenstände du besitzt.");
        printRow("", "", "");
        printRow("Nimm Item", "N.[Item]", "Legt einen erreichbaren Gegenstand ins Inventar,");
        printRow("", "", "z. B. \"n.Zellenschlüssel\".");
        printRow("", "", "");
        printRow("Betrachte Item", "B.[Item]", "Zeigt eine (B)eschreibung zu Gegenständen im");
        printRow("", "", "Inventar oder Objekten im aktuellen Raum an.");
        printRow("", "", "");
        printRow("Verwende Item", "V.[Item]", "Verwendet einen Gegenstand, der sich");
        printRow("", "", "im Inventar oder im aktuellen Raum befindet:");
        printRow("", "", "· Schriftrollen/Formeln, um sie zu lesen");
        printRow("", "", "· Taschen/Behälter, um Inhalt hervorzuholen");
        printRow("", "", "· Schlüssel/Sonstiges, um es im Raum anzuwenden");
        printRow("", "", "");
        printRow("Kombiniere Items", "K.[Item].[Item]", "Kombiniert zwei Items aus dem Inventar,");
        printRow("(und braue Tränke)", "", "z. B. \"k.Papier.Stift\" -> erhalte Zeichnung.");
        printRow("", "", "Braue Tränke aus Zutaten gleicher Farbe. ");
        printRow("", "", "");
        printRow("Gehe in Richtung", "G.[Richtung]", "Verlässt den Raum in gewählter Richtung,");
        printRow("(Raum wechseln)", "", "(N)ord, (O)st, (S)üd, (W)est, (h)och, (r)unter,");
        printRow("", "", "z. B. \"G.Norden\" oder einfach \"g.n\".");
        printRow("", "", "");
        printRow("Raum ansehen", "(R)aum", "Beschreibt den aktuellen Raum erneut.");
        printRow("", "", "");
        printRow("Spielanleitung", "(H)ilfe", "Ruft diese Anleitung auf.");
        printRow("Kampftutorial", "Kampf", "Ruft die Anleitung zum Kampfsystem auf.");
        printRow("Rätselhilfe", "Tipp", "Erhalte einen Hinweis zu Beschwörungsformeln.");
        printRow("", "", "");
        printRow("Beenden", "Ende", "Beendet das Spiel.");
        System.out.println();
        Format.printText("\033[1mGroß-/Kleinschreibung wird ignoriert. Copy-paste ist hilfreich.\033[0m");
        Format.printLineFooter();
        System.out.println();
    }
    public static void helpBattle() {
        System.out.println();
        Format.printLineHeader("Kampftutorial");
        Format.printText("Maleficarius lässt einen Dämonen für sich kämpfen und unterstützt ihn mit Hexerei.");
        System.out.println();
        Format.printText("Zu Beginn des Kampfes beschwörst du einen Dämon. Wenn du am Zug bist, wird eine Liste mit Optionen angezeigt. Oben stehen die Fähigkeiten des Dämons, unter der gestrichelten Linie die Möglichkeiten von Maleficarius. Nach deinem Dämon sind die Gegner an der Reihe. Soll Maleficarius handeln, kann er dies vor dem Dämon tun, ohne dass dessen Zug verfällt. Einen Zauber zu wirken, kostet Mana (MP).");
        System.out.println();
        Format.printText("Jeder Dämon verfügt über drei Fähigkeiten: Einen Angriff gegen einen Gegner, einen Angriff gegen alle Gegner und eine Fähigkeit, die den Dämon selbst verstärkt.");
        System.out.println();
        Format.printText("Beispiel für eine Kampfsituation:");
        System.out.println();
        Format.printText(
                """
                        [NAME GEGNERTEAM]
                        Wache Alfred        (23/50 HP)                 <--- Name und Lebenspunkte der Gegner
                        Wache Helga         (45/50 HP) – Üble Saat (2) <--- Wirkende Zauber und übrige Dauer
                        Wache Wenzel        (50/50 HP)
                        
                        ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
                        
                        [NAME DÄMON]        (87/120 HP)      <--- Name und Lebenspunkte des aktiven Dämons
                        [1] [Einzelangriff]                  <--- Dämon-Angriff gegen einzelnen Gegner
                        [2] [Flächenangriff]                 <--- Dämon-Angriff gegen alle Gegner
                        [3] [Selfbuff]                       <--- Dämon wirkt eine Fähigkeit auf sich selbst
                        --------------------------------------------------
                        [4] Hexerei                          <--- Maleficarius wirkt einen Zauber
                        [5] Beschwören                       <--- Maleficarius beschwört einen anderen Dämon
                        >                                    <--- Eingabeprompt für Spieler"""
        );
        System.out.println();
        Format.printText("Den meisten konventionellen Angriffen kann mit gewisser Chance ausgewichen werden. Die Flüche eines Hexenmeisters binden sich an die Seele eines Wesens und verfehlen niemals.");
        System.out.println();
        Format.printText("Du kannst einen neuen Dämon beschwören, anschließend sind aber zuerst die Gegner an der Reihe. Zu jedem Zeitpunkt kann nur ein Dämon im Kampf sein.");
        System.out.println();
        Format.printText("Fallen die HP eines Dämons auf 0, kannst du einen neuen beschwören. Nach dem Kampf erhalten besiegte Dämonen 1 HP zurück. Wurden alle deine Dämonen besiegt, ist Maleficarius' Ende gekommen.");
        System.out.println();

        Format.printLineFooter();
        System.out.println();
    }
    // endregion
}

