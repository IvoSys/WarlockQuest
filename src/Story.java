import java.util.Random;
import java.util.Scanner;

public class Story {

    static Scanner sc = new Scanner(System.in);
    static String input = "0";

    static Random rnd = new Random();

    static int refuseViolence = 0;
    static String daimonDidNotUnderstand = "DAIMON: \"Was nuschelst du da in deinen Ziegenbart?\" \n";

    public static void inputLine() {
        System.out.print("> ");
        input = sc.nextLine().toLowerCase().trim();
    }
    public static void enterToContinue() {
        System.out.println("(Weiter mit Eingabetaste …)");
        System.out.print("> ");
        try {
            do {
                System.in.read();
                System.out.println();
            } while(System.in.available() > 0);

        }
        catch(Exception e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}

class Daimon extends Story {
    public static void speak() {
        if (Player.room.daimon != null)
            System.out.printf("DAIMON: \"%s\"\n", Player.room.daimon);        // Daimon-Kommentar für diesen Raum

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
        System.out.println(
                """
                        DAIMON: "Malefiz, alter Halunke, da hast du dir aber was eingebrockt!
                        Kein Wunder, dass ein Griesgram wie du irgendwann im Kerker endet."
                        
                        Daimon, dein persönliches Teufelchen, erscheint in einer aufbrausenden Flamme,
                        hockt sich betont lässig auf deine Schulter und spielt schelmisch mit seiner Schwanzspitze.
                        """);
        do {
            System.out.println(
                    """
                            Wähle eine Antwort:
                            [1]\t Ich kann diesen Spitznamen nicht leiden.
                            [2]\t Diese Zelle ist furchtbar.
                            [3]\t Ich kann dich nicht ausstehen.
                            [4]\t Ich hasse den König.
                            [0]\t (Schweigen)"""
            );
            inputLine();
            switch (input) {
                case "1":
                    System.out.println("DAIMON: \"Und ich kann meinen richtigen Namen nicht leiden. Hat dich aber auch nicht interessiert. \nIm Gegenteil, der Herr Liebwerk muss natürlich ein Riesending darum aufziehen, mit Beschwörungsformel und allem. \nTja.\"");
                    enterToContinue();
                    break;
                case "2":
                    System.out.println("DAIMON: \"Dabei siehst du so aus, als hättest du lange bei deiner Mutter im Keller gewohnt.\"");
                    enterToContinue();
                    break;
                case "3":
                    System.out.println("DAIMON: \"Du kannst ja nicht mal dich selbst ausstehen.\"");
                    enterToContinue();
                    break;
                case "4":
                    System.out.println("DAIMON: \"Ach, er dich auch. Aber mich mag er bestimmt – schau, die Gitterstäbe \nstehen gerade so weit auseinander, dass du nicht durchpasst, ich aber schon.\"");
                    enterToContinue();
                    break;
                case "0":
                    System.out.println("Eine Weile sitzt ihr schweigend da.");
                    enterToContinue();
                    System.out.println("Irgendwann wird Daimon auf deine Umhängetasche aufmerksam.");
                    break;
                default:
                    System.out.println(daimonDidNotUnderstand);
            }
        } while (!input.equals("0"));
    }
    public static void intro2() {
        System.out.println(
                """
                        DAIMON: "Ach schau, du hast ja noch deinen ganzen Kram dabei. Zauberbuch, Alchemiebeutel …
                        Nimmt man dem bösen Hexenmeister sowas nicht weg, bevor man ihn in den Kerker wirft?
                        """
        );
        do {
            System.out.println(
                    """
                            Wähle eine Antwort:
                            [1]\t Sie haben die Seiten aus dem Zauberbuch gerissen.
                            [2]\t Sie haben meine Trankzutaten gestohlen.
                            [3]\t Sie haben den Codex infernalis verunstaltet!
                            [4]\t Ich muss ganz von vorne anfangen.
                            [0]\t (Schweigen)"""
            );
            inputLine();
            switch (input) {
                case "1":
                    System.out.println("In gespielter Bestürzung wirft sich Daimon einen Handrücken vor die Stirn.");
                    System.out.println("DAIMON: \"Oh nein! Dabei dienen die Runen in den Formeln doch als Fokus, um die Magick zu kanalisieren. \nSelbst wenn du die Arcana aus dem Gedächtnis wüsstest, ließen sie sich ohne das Zauberbuch nicht adäquat katalysieren!\"");
                    enterToContinue();
                    System.out.println("DAIMON: \"… so klingst du, Malibub. So klingst du.\"");
                    enterToContinue();
                    break;
                case "2":
                    System.out.println("DAIMON: \"Ugh, wer klaut denn Molchaugen und Spinnenbeine?! Wer, Mal, wer?");
                    System.out.println("Also abgesehen von Leuten, die sich Getränke daraus mixen. Wie du.\"");
                    enterToContinue();
                    break;
                case "3":
                    System.out.println("DAIMON: \"Und ausgerechnet meine Seite haben sie übersehen, so ein … Glück!");
                    System.out.println("Du kannst also keine gefährlichen Dämonen herbeirufen und bist wehrlos wie ein Säugling.\"");
                    enterToContinue();
                    System.out.println("DAIMON: \"Sieh mich nicht so an, ich bin nicht SO ein Dämon!");
                    System.out.println("Wenn du hier rauskommst und die Wachen dich erwischen, verarbeiten sie dich zu Hexerhack.\"");
                    enterToContinue();
                    break;
                case "4":
                    System.out.println("DAIMON: \"Nicht gaaaanz von vorne, du hast doch mich, Maleficus! \nLass uns ein paar Flüche lernen, Tinkturen brauen und Dämonen versklaven! \nUnd dann stürzen wir den König und unterwerfen das Reich!\"");
                    enterToContinue();
                    System.out.println("DAIMON: \"Also … gleich sobald du hier raus bist.\"");
                    enterToContinue();
                    break;
                case "0":
                    System.out.println("Wieder sitzt ihr schweigend da. Wie kommst du nun aus dieser Zelle heraus? \n");
                    break;
                default:
                    System.out.println(daimonDidNotUnderstand);
            }
        } while (!input.equals("0"));

    }
    public static void getKey000() {
        System.out.println();
        System.out.println(
                """
                        Maleficarius liegt etwas auf der Zunge:
                        [1]\t Sei einfach still.
                        [2]\t Was … bist du eigentlich?
                        [3]\t Kannst du dich durch die Gitterstäbe zwängen?
                        [4]\t Kannst du den Wärter mit Dämonenmagie in Brand stecken?
                        [0]\t (Lieber schweigen)"""
        );
        inputLine();
        switch (input) {
            case "1": System.out.println("DAIMON: \"Na klar, Chef!\""); break;
            case "2": System.out.println("DAIMON: \"Ein Teil von jener Kraft, die stets das Böse will und stets das Gute schafft.\""); break;
            case "3":
                System.out.println("DAIMON: \"Ach, auf einmal hast du's eilig und willst meine Hilfe, was? \nNa gut, bin ja nicht so ein Sauertopf wie du …\" \n\nDaimon schlüpft durch die Gitterstäbe und fingert den Schlüssel aus dem Gürtelring \ndes Wärters, der dies mit verschlafenem Grunzen quittiert. Dann kehrt das Teufelchen \nzu dir zurück, dreht noch einmal um, verknotet dem Wärter die Schnürsenkel, \nhuscht zurück in die Zelle und hält dir den Zellenschlüssel unter die Nase. \nDAIMON: \"Da, nimm!\"");
                BuildCastle.jail000.loot.add(BuildCastle.jail000.reward);
                Player.room.reward = null;
                break;
            case "4": refuseViolence(); break;
            case "0": break;
            default: System.out.println(daimonDidNotUnderstand);
        }
    }
    public static void refuseViolence() {
        if (refuseViolence == 0) {
            refuseViolence++;
            System.out.println("DAIMON: \"Ich bin nicht SO ein Dämon!\"");
        } else {
            refuseViolence++;
            System.out.printf("DAIMON: \"Ich sag's dir jetzt zum %d. Mal: Ich bin nicht SO ein Dämon!\" \n", refuseViolence);
        }
    }
    public static void solved000Comment() {
        System.out.println("DAIMON: \"Und jetzt lächle und sag brav danke.\"");
        System.out.println(
                "Wähle eine Antwort: \n" +
                        "[1]\t … \n" +
                        "[2]\t … danke. "
        );
        inputLine();
        switch (input) {
            case "1": System.out.println("DAIMON: \"Meh, was hab ich erwartet.\""); break;
            case "2": System.out.println("DAIMON: \"Na, das hat doch gar nicht weh getan!\""); break;
            default:
                System.out.println(daimonDidNotUnderstand);
        }
        System.out.println();
        System.out.println("Maleficarius kann aus der Zelle heraustreten und sich im Kerker frei bewegen. \nDer Hexer sieht sich noch einmal um:");
        enterToContinue();
    }
    public static void brainstorm012() {
        System.out.println();
        System.out.println(
                """
                        Maleficarius liegt etwas auf der Zunge:
                        [1]\t Sei einfach still.
                        [2]\t Was … bist du eigentlich?
                        [3]\t Kannst du die Wachen mit deinen Dämonenklauen ist Stücke reißen?
                        [0]\t (Lieber schweigen)""");
        inputLine();
        switch (input) {
            case "1":
                System.out.println("DAIMON: \"Na klar, Chef!\"");
                break;
            case "2":
                System.out.println("DAIMON: \"Ach Malefex, frag ich dich etwa, warum sie dich in den Kerker geworfen haben?\"");
                break;
            case "3":
                refuseViolence();
                break;
            case "0":
                break;
            default:
                System.out.println(daimonDidNotUnderstand);
        }
    }
    public static void forAlfred010() {
        System.out.println("Daimon spuckt auf Aufseher Ottos Leiche.\nDAIMON: \"Das war für Alfred!");
        System.out.println("""
            Wähle eine Antwort:
            [1] … Alfred haben wir vorhin vermutlich selbst umgebracht.
            [2] Der Mann hatte recht, Essiggurken und Käsebrot gehören zusammen.
            [0] (Schweigen)
            """);
        inputLine();
        switch (input) {
            case "1": System.out.println("DAIMON: \"Er hätte es sicher so gewollt, dass wir den Aufseher auch umlegen!\""); break;
            case "2":
                System.out.println("DAIMON: \"Ja ja, wie Leberwurst und Butter.\"\n");
                System.out.println("""
                Wähle eine Antwort:
                [1] Du bist wahrhaftig eine Kreatur aus der Hölle.
                [2] Genau.""");
                inputLine();
                switch (input) {
                    case "1": System.out.println("DAIMON: \"Und doch ist Leberwurst mit Butter eine irdische Erfindung. Die Teufel sind schon hier.\""); break;
                    case "2": System.out.println("DAIMON: \"Das war Sarkasmus, du Monstrum.\""); break;
                    default: System.out.println(daimonDidNotUnderstand); break;
                }
                break;
            case "0": System.out.println("DAIMON: \"Aber nett von dir, dass du ihm das Käsebrot WIRKLICH gemacht hast, obwohl das Ganze eh nur ein Trick war.\""); break;
            default: System.out.println(daimonDidNotUnderstand); break;
        }
    }
    // endregion
}

class Descriptions extends Story {
    //region Items mit langen Beschreibungen
    static String daimonDesc = """
            Dieses Teufelchen hat Maleficarius vor einer Weile an sich gebunden, nun
            nimmt es vornehmlich auf seiner Schulter Platz und erteilt unerbetene Ratschläge.
            Der Pakt zwingt Daimon, den Hexer zu unterstützen. Nichts zwingt ihn, angenehm zu sein.
            … Ob es so eine gute Idee war, diesen Plagegeist zu beschwören?""";

    static String malDesc = """
            Meister Maleficarius Liebwerk, der große Hexenmeister, Alchemist und Dämonologe,
            trägt eine bodenlange violette Robe, hohe Stiefel und eine Umhängetasche mit wichtigen
            Büchern und Utensilien. Seine schmalen Lippen werden von einem Ziegenbart eingerahmt.
            Maleficarius hält sich überwiegend in Kellern auf; nicht einmal dort lacht er.""";

    static String bookBlackArtsDesc =
            """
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
            case 1: dialogue001(); break;
            case 20: dialogue020(); break;
            default: System.out.println("Niemand da."); break;
            }
    }
    // region NPC-Dialoge

    public static void dialogue000() {
        System.out.println("DAIMON: \"Den solltest du lieber schlafen lassen.\"");
    }

    public static void dialogue001() {
        System.out.println("DAIMON: \"Den solltest du lieber schlafen lassen.\"");
    }

    public static void dialogue020() {
        if (!Player.inv.contains(BuildItems.cheeseBread) && !Player.inv.contains(BuildItems.sandwich)) {
            System.out.println("STIMME HINTER DER TÜR: \"Alfred? ALFRED! Schleichst du da draußen herum?");
            System.out.println(
                    """
                            Wähle eine Antwort:
                            [1]\t Nein.
                            [2]\t … ja?
                            [0]\t (Lieber schweigen)"""
            );
            inputLine();
            switch (input) {
                case "1": System.out.println("STIMME HINTER DER TÜR: \"Alfred, du Witzbold. Bring mir lieber mein abendliches Käsebrot. \nUnd zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
                case "2": System.out.println("STIMME HINTER DER TÜR: \"Was Alfred, bist du dir nicht mal deiner eigenen Identität sicher? \nSei nicht so ein Waschlappen und bring mir mein abendliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
                case "0": System.out.println("STIMME HINTER DER TÜR: \"Alfred? Aaaaalfred!\""); System.out.println("Du entfernst dich."); break;
                default: System.out.println("STIMME HINTER DER TÜR: \"Alfred, mit dem Herumgedruckse wird das noch länger nichts mit der Beförderung. \nSei nicht so ein Waschlappen und bring mir mein abendliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
            }
        }
        else if (Player.inv.contains(BuildItems.cheeseBread)) {
            System.out.println("STIMME HINTER DER TÜR: \"Alfred? Hast du endlich mein Käsebrot? Hast du's auch richtig gemacht?");
            System.out.println(
                    """
                            Wähle eine Antwort:
                            [1]\t Nein.
                            [2]\t Einmal Käsebrot. Mit Käse. Und Brot. Was könnte man da falsch machen?
                            [0]\t (Lieber schweigen)"""
            );
            inputLine();
            switch (input) {
                case "1": System.out.println("STIMME HINTER DER TÜR: \"Dann mach mal hinne, Alfred!"); break;
                case "2": System.out.println("STIMME HINTER DER TÜR: \"Man könnte zum Beispiel die Essiggurke vergessen, Alfred. \nMan könnte sie sogar STÄNDIG vergessen, wie du, Alfred. \nDeshalb schiebst du nach sechs Monaten auch immer noch Wachdienst. \nUnd selbst den kriegst du nur, weil die Gefängniszellen von alleine zu bleiben, Alfred. \nUnd jetzt leg verdammt noch mal Essiggurke aufs Käsebrot!\""); System.out.println("\nDAIMON: \"Uff, der ist ja fast so ein schlechter Chef wie du, Mal.\""); break;
                case "0": System.out.println("STIMME HINTER DER TÜR: \"Alfred? Aaaaalfred!\""); System.out.println("Du entfernst dich."); break;
                default: System.out.println("STIMME HINTER DER TÜR: \"Alfred, mit dem Herumgedruckse wird das noch länger nichts mit der Beförderung. \nSei nicht so ein Waschlappen und bring mir mein mittägliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\""); break;
            }
        }

        else if (Player.inv.contains(BuildItems.sandwich)) {
            System.out.println("STIMME HINTER DER TÜR: \"Alfred? Hast du endlich mein Käsebrot? Hast du's auch richtig gemacht?");
            System.out.println(
                    """
                            Wähle eine Antwort:
                            [1]\t Nein.
                            [2]\t Einmal Käsebrot mit Essiggurke für den Chef.
                            [0]\t (Lieber schweigen)"""
            );
            inputLine();
            switch (input) {
                case "1":
                    System.out.println("STIMME HINTER DER TÜR: \"Dann mach mal hinne, Alfred!");
                    break;
                case "2":
                    BuildCastle.bath020.south = true;
                    BuildCastle.bath020.daimon = BuildCastle.bath020.daimonSolved;
                    BuildCastle.bath020.descDoors = BuildCastle.bath020.descDoorsB;
                    Item.consume(BuildItems.sandwich);
                    System.out.println("STIMME HINTER DER TÜR: \"Wurde auch Zeit.\"");
                    System.out.println("Mit einem Klacken wird die Tür entriegelt, öffnet sich einen Spalt, eine Hand kommt hervor, greift sich das Käsebrot und zieht sich hinter die Tür zurück. \nDie Tür schließt sich wieder, doch das Schloss klickt nicht erneut.");
                    break;
                case "0":
                    System.out.println("STIMME HINTER DER TÜR: \"Alfred? Aaaaalfred!\"");
                    System.out.println("Du entfernst dich.");
                    break;
                default:
                    System.out.println("STIMME HINTER DER TÜR: \"Alfred, mit dem Herumgedruckse wird das noch länger nichts mit der Beförderung. \nSei nicht so ein Waschlappen und bring mir mein mittägliches Käsebrot. Und zwar WIE ÜBRLICH, und ein wenig zackig!\"");
                    break;
            }
        }

    }

    // endregion
}

class Intro extends Story {
    // region Intro-Methoden
    public static void intro() {
        System.out.println(
                """
                        Dieses Mal ist der König zu weit gegangen!
                        Du, Maleficarius Liebwerk, der größte Hexenmeister, Alchemist und Dämonologe im Diesseits,
                        sollst "ethisch nicht mehr tragbar" sein?! Lächerlich! Wo stünde dieses kümmerliche Reich
                        schon ohne deine Forschung? "Aber Meister Liebwerk, Ihr lÄsTeRt DeR ScHöPfUnG GoTtEs!". Pahh!
                        
                        Und dann haben sie dich in den Kerker geworfen. Bauerntrampel ohne Ambition oder Vorstellungskraft! 
                        Es wird Zeit, den König über kleiner Flamme zu rösten!
                        
                        Dein Kopf brodelt vor Wut. Erst einmal solltest du wieder zu klaren Gedanken kommen.
                        """
        );
        enterToContinue();
    }
    public static void needHelp() {
        System.out.println("Du hast dich etwas beruhigt. Also, wie ging das Ganze hier noch gleich?");
        System.out.println("Anleitung anzeigen? (j/n)");
        System.out.print("> ");

        input = sc.nextLine().toLowerCase().trim();
        if (input.contains("j")){
            Tutorials.help();
            enterToContinue();
        }
        System.out.println("Du siehst dich noch einmal um: ");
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
            der Text von verbrannte Stellen unterbrochen:
            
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
        System.out.println("Wie nennt man den Dämon, dessen wahren Namen du suchst?");
        inputLine();
        if (input.contains("gehörnt"))
            System.out.println(answer + trueNameDem01);
        else if (input.contains("entflammt"))
            System.out.println(answer + trueNameDem02);
        else if (input.contains("abgründig"))
            System.out.println(answer + trueNameDem03);
        else
            System.out.println("Ein solcher Dämon wandelt nicht auf Erden.");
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
        System.out.println(riddleTexts[num-1]);
        inputLine();
        if (input.toLowerCase().contains(riddleSolvs[num-1].toLowerCase())) {
            System.out.println(riddleConfs[num-1]);
            solved = true;
        } else {
            int numWrong = rnd.nextInt(riddleWrongs.length);
            System.out.println(riddleWrongs[numWrong]);
        }
        return solved;
    }

    public static void nextRiddle(){
        if (riddleCounter < riddleTexts.length) {
            System.out.println(riddleTexts[riddleCounter]);
            inputLine();
            if (input.toLowerCase().contains(riddleSolvs[riddleCounter].toLowerCase())) {
                System.out.println(riddleConfs[riddleCounter]);
                riddleCounter++;
            } else {
                int numWrong = rnd.nextInt(riddleWrongs.length);
                System.out.println(riddleWrongs[numWrong]);
            }
        }  else {
            System.out.println("Du hast schon alle Rätsel gelöst!");
        }
    }

    public static void showAnswer(){
        String answer = "Das ist natürlich: ";
        System.out.println("Wie lautet das Rätsel?");
        inputLine();
        if (input.contains(riddleText01.toLowerCase()))
            System.out.println(answer + riddleSolv01);
        else if (input.contains(riddleText02.toLowerCase()))
            System.out.println(answer + riddleSolv02);
        else if (input.contains(riddleText03.toLowerCase()))
            System.out.println(answer + riddleSolv03);
        else if (input.contains(riddleText04.toLowerCase()))
            System.out.println(answer + riddleSolv04);
        else if (input.contains(riddleText05.toLowerCase()))
            System.out.println(answer + riddleSolv05);
        else
            System.out.println("Keine Ahnung!");
    }

    // endregion
}

class Tutorials extends Story {
    // region Tutorial-Methoden
    public static void help() {
        System.out.println(
                """
                        
                        =================================================== BEFEHLE ================================================================ 
                        Immer, wenn "+++ Zeit zu handeln! +++" angezeigt wird, können folgende Befehle genutzt werden:
                        
                        Handlung\t\t\t| Eingabe\t\t\t| Effekt
                        ----------------------------------------------------------------------------------------------------------------------------
                        Daimon fragen\t\t| (D)aimon \t\t\t| Bittet das Teufelchen auf deiner Schulter um Hilfe. Tue dies regelmäßig!   
                        \t\t\t\t\t|\t\t\t\t\t|               
                        Person ansprechen\t| (A)nsprechen \t\t| Beginnt ein Gespräch, wenn eine interessierte Person anwesend ist. 
                        \t\t\t\t\t|\t\t\t\t\t|
                        Status anzeigen\t\t| (S)tatus\t\t\t| Zeigt den Stand von Lebenspunkten (HP) und Mana (MP) an.
                        Zauberbuch\t\t\t| (Z)auber\t\t\t| Listet die von dir gelernten Zauber auf, nutze sie im Kampf.
                        Codex infernalis\t| (C)odex\t\t\t| Öffnet das Nachschlagewerk zu den dir dienenden Dämonen.
                        Inventar zeigen\t\t| (I)tems\t\t\t| Zeigt an, welche Gegenstände du besitzt.
                        \t\t\t\t\t|\t\t\t\t\t|                        
                        Nimm Item\t\t\t| N.[Item]\t\t\t| Legt einen erreichbaren Gegenstand ins Inventar, z. B. "n.Zellenschlüssel".
                        \t\t\t\t\t|\t\t\t\t\t|
                        Betrachte Item\t\t| B.[Item]\t\t\t| Zeigt eine genauere (B)eschreibung zu Gegenständen im Inventar 
                        \t\t\t\t\t|\t\t\t\t\t| \toder Objekten im aktuellen Raum an.
                        \t\t\t\t\t|\t\t\t\t\t|
                        Verwende Item \t\t| V.[Item]\t\t\t| Verwendet einen Gegenstand im Inventar oder im aktuellen Raum:                         
                        \t\t\t\t\t|\t\t\t\t\t| \t· Verwende Schriftrollen und Formeln, um die darin verborgenen Künste zu erlernen.
                        \t\t\t\t\t|\t\t\t\t\t| \t· Verwende Taschen und Behälter, um die Inhalte auszupacken und ins Inventar zu legen.
                        \t\t\t\t\t|\t\t\t\t\t| \t· Verwende Schlüssel und sonstige Items, um sie im aktuellen Raum anzuwenden.
                        \t\t\t\t\t|\t\t\t\t\t| \tz. B. "v.Zellenschlüssel", "v.Schriftrollenbehälter"
                        \t\t\t\t\t|\t\t\t\t\t|
                        Kombiniere Items\t| K.[Item].[Item]\t| Kombiniert zwei Items aus dem Inventar miteinander,
                        (und braue Tränke)\t| \t\t\t\t\t| \tz. B. "k.Papier.Stift" -> Maleficarius erhält eine Zeichnung.
                        \t\t\t\t\t| \t\t\t\t\t| \tBraue außerdem Tränke, indem du Alchemiezutaten gleicher Farbe kombinierst.                        
                        \t\t\t\t\t|\t\t\t\t\t|
                        Gehe in Richtung\t| G.[Richtung]\t\t| Versucht, den aktuellen Ort in gewählter Richtung zu verlassen.
                        (Raum wechseln)\t\t| \t\t\t\t\t| \tRichtungen: Nord (N), Ost (O), Süd (S), West (W), hoch (h), runter (r),
                          \t\t\t\t\t| \t\t\t\t\t| \tz. B. "G.Norden" oder einfach "g.n".                        
                        \t\t\t\t\t|\t\t\t\t\t|
                        Raum ansehen\t\t| (R)aum \t\t\t| Zeigt erneut Namen und Beschreibung des aktuellen Raums an.
                        \t\t\t\t\t|\t\t\t\t\t|\s
                        Spielanleitung\t\t| (H)ilfe \t\t\t| Ruft diese Anleitung auf.
                        Kampftutorial\t\t| Kampf \t\t\t| Ruft die Anleitung zum Kampfsystem auf.
                        Rätselhilfe\t\t\t| Tipp \t\t\t\t| Erhalte einen Hinweis, wenn du beim Binden von Dämonen nicht weiterkommst.
                        \t\t\t\t\t|\t\t\t\t\t|
                        Mitwirkende\t\t\t| Credits \t\t\t| Zeigt die Mitwirkenden.
                        Beenden\t\t\t\t| Ende \t\t\t\t| Beendet das Spiel.
                        
                        Groß-/Kleinschreibung wird ignoriert. Copy-paste ist hilfreich.                        
                        ============================================================================================================================
                        """
        );
    }
    public static void helpBattle() {
        System.out.println(
                """
                        ================================================= KAMPFTUTORIAL =================================================
                        Maleficarius lässt einen Dämonen für sich kämpfen und unterstützt ihn mit Hexerei.
                        
                        Zu Beginn des Kampfes beschwörst du einen Dämon. Wenn du am Zug bist, wird eine Liste mit Optionen angezeigt.
                        Oben stehen die Fähigkeiten des Dämons, unter der gestrichelten Linie die Möglichkeiten von Maleficarius.
                        Nach deinem Dämon sind die Gegner an der Reihe. Soll Maleficarius handeln, kann er dies vor dem Dämon tun,
                        ohne dass dessen Zug verfällt. Einen Zauber zu wirken, kostet Mana (MP).
                        
                        Jeder Dämon verfügt über drei Fähigkeiten: Einen Angriff gegen einen Gegner,
                        einen Angriff gegen alle Gegner und eine Fähigkeit, die den Dämon selbst verstärkt.
                        
                        Beispiel für eine Kampfsituation:
                        
                        [NAME GEGNERTEAM]
                        Wache Alfred\t(23/50 HP) \t\t\t\t\t<--- Name und Lebenspunkte der Gegner
                        Wache Helga\t(45/50 HP) – Üble Saat (2)\t<--- Auf Gegner wirkende Zauber und verbleibende Dauer
                        Wache Wenzel\t(50/50 HP)\t\s
                        
                        ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
                        
                        [NAME DÄMON] \t(87/120 HP)\t\t<--- Name und Lebenspunkte des aktiven Dämons
                        [1] [Einzelangriff]\t\t\t\t<--- Dämon-Angriff gegen einzelnen Gegner
                        [2] [Flächenangriff]\t\t\t<--- Dämon-Angriff gegen alle Gegner
                        [3] [Selfbuff]\t\t\t\t\t<--- Dämon wirkt eine Fähigkeit auf sich selbst
                        ------------------------------------------------------------------------
                        [4] Hexerei\t\t\t\t\t\t<--- Maleficarius wirkt einen Zauber
                        [5] Beschwören\t\t\t\t\t<--- Maleficarius beschwört einen anderen Dämon
                        >\s
                        
                        Neben ">" gibst du die Zahl der gewünschten Aktion ein.
                        
                        Den meisten konventionellen Angriffen kann mit gewisser Chance ausgewichen werden.
                        Die Flüche eines Hexenmeisters binden sich an die Seele eines Wesens und verfehlen niemals.
                        
                        Du kannst einen neuen Dämon beschwören, anschließend sind aber zuerst die Gegner an der Reihe.
                        Zu jedem Zeitpunkt kann nur ein Dämon im Kampf sein.
                        
                        Fallen die HP eines Dämons auf 0, kannst du einen neuen beschwören.
                        Nach dem Kampf erhalten besiegte Dämonen 1 HP zurück.
                        Wurden alle deine Dämonen besiegt, ist Maleficarius' Ende gekommen.
                        =======================================================================================================
                        """
        );
    }
    // endregion
}

