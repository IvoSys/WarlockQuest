public class BuildCastle {

    // Zuerst Schloss als 3D-Array anlegen
    static Room[][][] castle = new Room[3][3][3];

    // region Räume
    // region RÄUME UG
    static Room jail000 = new Room(
        -1,
        "Gefängniszelle",
        "Eine klamme Nische hinter Eisenstangen, gegenüber schnarcht ein Wärter zusammengesunken an einem Tisch. Klassiker.",
        "Die Tür nach Osten ist nur angelehnt, aber erst mal musst du dich aus der Zelle befreien.",
        "Bei dem Schnarchen ist's nur eine Frage der Zeit, bis der Wärter die Gitterstäbe selbst durchgesägt hat …",

        null,
        null,
        null,

        null,
        null,

        "Mit rostigem Knarzen schwingt die Zellentür auf.",
        null,
        null,
        BuildItems.key000,

        null,

        false, false, false, false, false, false
    );

    static Room dungeon000 = new Room(
            -1,
            "Kerker",
            "Der Wachraum liefert guten Blick auf die westliche Zelle – wenn man wach bleibt. Der Wächter schläft immer noch, während auf dem Tisch eine Stundenkerze abbrennt. Daneben stehen ein Humpen und eine Schale. Spielkarten liegen wild auf der Tischplatte verteilt.",
            "Durch die offene Tür im Osten kriecht ein kalter Zug.",
            "Sieh zu, dass du ein paar Schriftrollen aus deinem Vorrat wiederbekommst, ohne Zauber und Beschwörungen wirst du im Handumdrehen wieder eingebuchtet.",

            "Der Wachraum liefert guten Blick auf die westliche Zelle, doch der Wächter ist verschwunden. Auf dem Tisch brennt eine Stundenkerze ab, daneben stehen ein Humpen und eine Schale. Spielkarten liegen wild auf der Tischplatte verteilt.",
            "War nur eine Frage der Zeit, bis der Wärter abhaut und Verstärkung holt. Aber mit den verknoteten Schnürsenkeln habe ich dir sicher einige wertvolle Sekunden verschafft!",
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, true, false, true, false, false
    );

    static Room ante001 = new Room(
            1,
            "Vorraum",
            "Der Vorraum des Untergeschosses. Im Norden sitzt eine mit \"Vorratskammer\" beschriftete Tür in der Wand. Hinter einer Gittertür – gesichert mit schwerem Vorhängeschloss – führt eine breite Steintreppe hinauf ins Erdgeschoss. Im Westen liegt der Kerker. Im Osten geht es zum Schlafsaal.",
            null,
            "Wie's aussieht, brauchst du einen Schlüssel, um nach oben zu kommen. Frag doch mal den, der hier das Sagen hat.",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            true, true, false, true, false, false
    );

    static Room dorm002 = new Room(
            2,
            "Südlicher Schlafsaal",
            "Im langgezogenen Schlafsaal ist es stickig und es riecht nach feuchter Wolle und kaltem Kaminrauch. Entlang der nackten Steinwände stehen Stockbetten aufgereiht, in manchen davon wälzen sich die Umrisse von Soldaten in unruhigem Schlaf, während aus der Ferne das Grölen einiger wacher Wachen schallt. Aus der Ostwand sind Steine ausgebrochen, die auf dem Boden verstreut liegen, doch hinter der Mauer tritt nur wurzeldurchzogenes Erdreich zutage. Maleficarius schleicht auf Zehenspitzen.",
            "Im Westen geht es in den Vorraum des Untergeschosses, der Schlafsaal erstreckt sich weiter nach Norden.",
            "Schau mal, da hat einer Mitternachtskraut auf dem Nachttisch liegen. Der hätte dem Gefängniswärter besser was davon abgegeben. Also besser für den Wärter, nicht für dich.",

            "Im langgezogenen Schlafsaal ist es stickig und es riecht nach feuchter Wolle und kaltem Kaminrauch. Entlang der nackten Steinwände stehen Stockbetten aufgereiht, in manchen davon wälzen sich die Umrisse von Soldaten in unruhigem Schlaf. Aus der Ostwand sind Steine ausgebrochen, die auf dem Boden verstreut liegen, doch hinter der Mauer tritt nur wurzeldurchzogenes Erdreich zutage. Maleficarius schleicht auf Zehenspitzen.",
            "Warum heißen Wachen 'Wachen', und warum werden sie ihrem Namen so selten gerecht?",
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            true, false, false, true, false, false
    );

    static Room office010 = new Room(
            10,
            "Offiziersquartier",
            "Auf dem schweren Holztisch in der Mitte des Raumes liegt eine Schriftrolle ausgebreitet, beschwert mit einem Glas mit einer konservierten dunklen Wurzel aus deinem eigenen Vorrat. An der Südwand sind Waffen- und Rüstungsständer mit Knüppeln, Schwertern, Schilden und Rüstungen aufgereiht. Im Kamin prasselt ein Feuer.",
            "Im Norden ist die Tür zurück in die Badestube angelehnt.",
            null,

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            BuildEncounters.encOffice010,

            true, false, false, false, false, false
    );

    static Room pantry011 = new Room(
            11,
            "Vorratskammer",
            "Eine Vielzahl von Gerüchen umgibt dich: Von der Decke hängen verschiedene Würste und Schinken, ein angeschnittener Laib Käse liegt auf einem Tisch, daneben einige in Leinen geschlagene Brote. An der Wand sind Fässer mit Bier und Wein aufgestapelt, ein weiteres Fass ist mit Essiggurken gefüllt.",
            "Eine Tür im Norden ist anscheinend von der anderen Seite verriegelt. Die Tür im Süden führt zurück in den Vorraum.",
            "Eine Vorratskammer! Nimm alles mit, was nicht niet- und nagelfest ist!",

            null,
            null,
            null,

            null,
            "Die nördliche Tür zur Küche wurde entriegelt. Die Tür im Süden führt in den Vorraum.",

            null,
            null,
            null,
            null,

            null,

            false, false, true, false, false, false
    );

    static Room dorm012 = new Room(
            12,
            "Nördlicher Schlafsaal",
            "Der nördliche Teil des Schlafsaals. Die Obergefreiten schlafen nicht in Stock- sondern in Einzelbetten. Durch eine grobe Tür dringt das Grölen einiger Wachen. Daimon trippelt gespannt auf deiner Schulter herum.",
            "Durch die Tür nach Norden geht es in die Wachkantine, nach Süden in den südlichen Teil Schlafsaals.",
            "Schau dir meine Arme an – dünn wie Zahnstocher! Ganz zu schweigen von den welken Lauchstangen, die dir aus den Schultern wuchern. Wenn du den Wachen ohne Argumentationsverstärker vor den Knüppel kommst, machen sie Ketzerkompott aus dir.",

            "Der nördliche Teil des Schlafsaals. Die Obergefreiten schlafen nicht in Stock- sondern in Einzelbetten.",
            "Jetzt hast du endlich SO einen Dämon. Also Mal, was hält dich noch – grau ist alle Theorie!",
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            true, false, true, false, false, false
    );

    static Room bath020 = new Room(
            20,
            "Badestube",
            "Am Westende ist ein Kessel aufgestellt, aus dem, wenn angeheizt, warmes Wasser geschöpft werden kann. Daneben ein großer Kübel mit kaltem Wasser. Einige Badezuber stehen im Raum verteilt. Hier und da liegen Haarbüschel am Boden. Im Norden steht eine schwere, fleckige Holzbank – anscheinend ein Operationstisch.",
            "Östlich geht es zur Küche. Im Süden eine Tür, darüber steht deutlich geschrieben: \"Offiziersstube, Waffenausgabe\". Sie ist abgeschlossen, aber ein Murmeln ist dahinter zu hören.",
            "Da drüben, die Offiziersstube, da murmelt wer. Vielleicht sollten wir einfach mal reinrufen, ob wer mit uns spricht?",

            "Am Westende ist ein Kessel aufgestellt, aus dem, wenn angeheizt, warmes Wasser geschöpft werden kann. Daneben ein großer Kübel mit kaltem Wasser. Einige Badezuber stehen im Raum verteilt. Hier und da liegen Haarbüschel am Boden. Im Norden steht eine schwere, fleckige Holzbank – anscheinend ein Operationstisch.",
            null,
            null,

            null,
            "Östlich geht es zur Küche. Im Süden eine Tür, darüber steht deutlich geschrieben: \"Offiziersstube, Waffenausgabe\".",

            null,
            null,
            "Der Horror-Chef hat die Tür zur Offiziersstube offen gelassen.",
            null,

            null,

            false, true, false, false, false, false
    );

    static Room kitchen021 = new Room(
            21,
            "Küche",
            "Eine kleine Küche für die Wachbelegschaft. Über der glimmenden Feuerstelle hängt ein großer Topf. Davon abgesehen, wurde die Küche anscheinend mehr für flüssige als feste Nahrung genutzt – verbeulte Zinnbecher und leere Karaffen stehen auf der Theke verteilt und es riecht nach billigem Wein und Kopfschmerzen.",
            "Nach Osten geht es in die Wachkantine, nach Westen in den Badesaal. Die Tür zur Vorratskammer im Süden ist mit einem Riegel gesichert.",
            "Der Krug geht so lange zum Munde, bis man bricht.",

            null,
            null,
            null,

            null,
            "Nach Osten geht es in die Wachkantine, nach Westen in den Badesaal. \nDie entriegelte Tür zur Vorratskammer im Süden steht einen Spalt weit offen.",

            null,
            null,
            null,
            null,

            null,

            false, true, false, true, false, false
    );

    static Room mess022 = new Room(
            22,
            "Wachkantine",
            "Der Speise- und Aufenthaltsraum der Wachbelegschaft.",
            "Die Tür im Süden führt in den Schlafsaal, nach Westen geht es in die Küche.",
            "Du solltest zusehen, deinen Dämon zu heilen, bevor es weitergeht. Also nicht mich – den mit der großen Axt.",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            BuildEncounters.encMess022,

            false, false, true, true, false, false
    );
    // endregion
    // region Räume EG
    static Room room100 = new Room(
            100,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room101 = new Room(
            101,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room102 = new Room(
            102,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room110 = new Room(
            110,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room111 = new Room(
            111,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room112 = new Room(
            112,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room120 = new Room(
            120,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room121 = new Room(
            121,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room122 = new Room(
            122,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );
    // endregion
    // region Räume OG
    static Room room200 = new Room(
            200,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room201 = new Room(
            201,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room202 = new Room(
            202,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room210 = new Room(
            210,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room211 = new Room(
            211,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room212 = new Room(
            212,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room220 = new Room(
            220,
            "name",
            "desc",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, false, false, false
    );

    static Room room221 = new Room(
            221,
            "name",
            "*** Hier werden Encounter getestet ***",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            BuildEncounters.encAnte001,

            false, false, false, false, false, false
    );

    static Room room222 = new Room(
            222,
            "name",
            "*** Im Raum westlich werden Encounter getestet ***",
            "descDoors",
            "daimon",

            null,
            null,
            null,

            null,
            null,

            null,
            null,
            null,
            null,

            null,

            false, false, false, true, false, false
    );
    // endregion
    //endregion

    // region Raumobjekt-Konstruktion;      Zuweisung unten in addRoomObjects()
                            // name 1-4, descFull, descEmpty, tryLoot, Item loot, useID           static RoomObject o = new RoomObject();
    //000 Zelle
    static RoomObject dummyKey = new RoomObject("dummyKey", "Schlüssel", "Zellenschlüssel", "Schlüsselring", "", "Ein rostiger Klumpen von Schlüssel, der dem Wärter am Gürtel hängt.", "Du kommst nicht dran.", null, 0);
    static RoomObject guard = new RoomObject("guard", "Wärter", "Wächter", "Gefängniswärter", "", "Ein leicht untersetzter Mann mit Schlagstock, Schlüsselring und schlechtem Schlafmanagement. Am Ring an seinem Gürtel baumelt gut sichtbar ein schwerer Schlüssel und erzittert bei jedem Schnarcher. ", "… nein.", null, 0);
    static RoomObject bars = new RoomObject("bars", "Eisenstangen", "Stangen", "Gitter", "", "Rostige Gitter. In einigen Jahren zerbröseln sie wahrscheinlich von allein.", "Wohl kaum.", null, 0);
    static RoomObject cell = new RoomObject("cell", "Nische", "Zelle", "Gefängniszelle", "", "Eine Zelle mit nichts als einer nackten Pritsche und einem stinkendem Eimer. Aber DICH nennen sie einen Unmenschen …", "Das ergibt keinen Sinn.", null, 0);
    static RoomObject cot = new RoomObject("cot", "Pritsche", "Bett", "Liege", "", "An erholsamen Schlaf ist auf diesem Gestell nicht zu denken.", "Ich bevorzuge mein eigenes Bett in meinem Quartier.", null, 0);
    static RoomObject bucket = new RoomObject("bucket", "Eimer", "Nachttopf", "Toilette", "", "Ein Eimer, um die natürlichen Bedürfnisse aufzufangen.", "Auf gar keinen Fall.", null, 0);
    static RoomObject door = new RoomObject("door", "Tür", "", "Diese mit Schmiedeeisen verstärkte Holztür führt nach Osten aus dem Kerker. Die Wärter vertrauen den Gitterstäben der Zelle anscheinend, denn die Zimmertür wiederum ist nur angelehnt.", "So funktioniert das nicht", null, 0);
    static RoomObject table = new RoomObject("table", "Tisch", "", "Auf dem Tisch, an dem der Wärter schläft, stehen ein Humpen und eine geschnitzte Schale, einige Spielkarten sind verteilt, und eine Kerze brennt langsam herunter.", "Der ganze Tisch ist zu sperrig zum Mitnehmen.", null, 0);
    static RoomObject playingCards = new RoomObject("playingCards", "Karten", "Spielkarten", "Kartenspiel", null, "Die Karten sind wild auf dem Tisch verteilt. Nicht feststellbar, ob das Deck vollständig ist.", "Keine Zeit.", null, 0);
    static RoomObject tankardAndBowl = new RoomObject("tankardAndBowl", "Humpen", "Krug", "Schale", "Schüssel", "", "In den Humpen kannst du von hier nicht hineinsehen, in der Schale ist irgend etwas Rotes.", "Du kommst nicht dran.", null, 0);
    static RoomObject candleClock = new RoomObject("candleClock", "Kerze", "Stundenkerze", "", "Eine Kerze zur Zeitmessung. Es muss später Abend sein.", "Die will ich nicht mit mir rumtragen", null, 0);

    //000 Kerker
    static RoomObject tankardAndBowl2 = new RoomObject("tankardAndBowl2", "Humpen", "Krug", "Schale", "Schüssel", "Der Humpen ist leer, in der Schale liegt ein einzelnes übriges Radieschen.", "Leer.", "Mich interessiert nur das Radieschen.", BuildItems.alche108, 0);
    static RoomObject guard2 = new RoomObject("guard2", "Wärter", "Wächter", "Gefängniswärter", "", "Ein leicht untersetzter Mann mit Schlagstock, Schlüsselring und schlechtem Schlafmanagement. ", "… nein.", null, 0);

    //001 Vorraum
    static RoomObject gate = new RoomObject("gate", "Gitter", "Gittertür", "Treppe", "", "Die Gittertür vor der Treppe ins Erdgeschoss ist fest verschlossen. Einen Schlüssel könntest du von einem Aufseher erhalten.", "Fest verankert.", null, 0);
    static RoomObject padlock = new RoomObject("padlock", "Vorhängeschloss", "Schloss", "", "Verschließt die Gittertür vor der Treppe ins Erdgeschoss. Einen Schlüssel könntest du von einem Aufseher erhalten.", "Hängt fest.", null, 0);

    //002 Südlicher Schlafsaal
    static RoomObject earth = new RoomObject("earth", "Erdreich", "Erde", "Kalte, wurzeldurchzogene, sich windende Erde. \nHalt – was sich dort windet, ist ein Wurm! Er sieht seltsam aus.", "Kalte, wurzeldurchzogene Erde.", "Weder kann, noch werde ich mich da durchwühlen wie Getier.", BuildItems.alche107, 0);
    static RoomObject rocks = new RoomObject("rocks", "Stein", "Steine", "Es sind Steine.", "Es sind Steine.", "Nein. Es sind nur Steine.", null, 0);

    //010 Offiziersstube
    static RoomObject sword = new RoomObject("sword", "Schwert", "Schwerter", "Waffe", "Waffen", "", "Eine Reihe geschliffener Schwerter schimmert in den Halterungen.", "Stichwaffen sind etwas für Straßenräuber.", null, 0);
    static RoomObject bat = new RoomObject("bat", "Knüppel", "Schlagstock", "Schlagstöcke", "", "Kantige Kiefernholzknüppel, geordnet in Reih und Glied.", "Schlagwaffen sind etwas für Kneipenschläger.", null, 0);
    static RoomObject shield = new RoomObject("shield", "Schild", "Schilde", "", "Polierte Schilde mit dem Wappen des Hauses, einem doppelköpfigen Adler mit Heiligenschein.", "Mit so einer Platte am Arm lassen sich keine Zauber wirken.", null, 0);
    static RoomObject armor = new RoomObject("armor", "Rüstung", "Rüstungen", "", "Einige Rüstungsgarnituren aus Leder, imprägniert mit dem Schweiß der Vorbesitzerinnen und Vorbesitzer.", "In so steifem Leder lassen sich kaum Zauber wirken. Und sie müffeln.", null, 0);

    //011 Vorratskammer
    static RoomObject sausage = new RoomObject("sausage", "Wurst", "Würste", "", "Haltbare Würste mit östlichen Gewürzen." ,"Danach ist mir gerade nicht.", null, 0);
    static RoomObject ham = new RoomObject("ham", "Schinken", "", "Intensiv über heimischem Nadelholz geräuchert.", "Danach ist mir gerade nicht", null, 0);
    static RoomObject beer = new RoomObject("beer", "Bier", "Bierfass", "", "Das dunkle Bier, für das das örtliche Kloster bekannt ist.", "Jetzt nicht.", null, 0);
    static RoomObject wine = new RoomObject("wine", "Wein", "Weinfass", "", "Vollmundiger Wein aus südlichen Gefilden.", "Jetzt nicht.",  null, 0);
    static RoomObject cheese = new RoomObject("cheese", "Käse", "Ein Laib nussig-cremiger und sehr nahrhafter Käse.", "Ein Laib nussig-cremiger und sehr nahrhafter Käse. Eine Scheibe hast du abgeschnitten.", "Mehr ist nicht nötig.", BuildItems.cheese, 0);
    static RoomObject bread = new RoomObject("bread", "Brot", "Ein Laib fluffiges Brot mit knuspernder Kruste.", "Ein Laib fluffiges Brot mit knuspernder Kruste. Eine Scheibe hast du abgeschnitten.", "Mehr ist nicht nötig.", BuildItems.bread, 0);
    static RoomObject pickles = new RoomObject("pickles", "Essiggurke", "Essiggurken", "Ein Fässchen Gurken, süß-sauer mit Senfkörnern und Dill eingelegt.", "Ein Fässchen Gurken, süß-sauer mit Senfkörnern und Dill eingelegt. Eine hast du dir rausgeholt.", "Mehr ist nicht nötig.", BuildItems.pickle, 0);

    //012 Nördlicher Schlafsaal

    //020 Badestube
    static RoomObject tub = new RoomObject("tub", "Badezuber", "Zuber", "Mit lauwarmem Seifenwasser angefüllt. Da schwimmt etwas … sind das Blüten?", "Mit lauwarmem Seifenwasser angefüllt.", "Viel zu schwer.", BuildItems.alche106, 0);
    static RoomObject water = new RoomObject("water", "Wasser", "", "Klares Wasser", "Gerade nicht.", null, 0);
    static RoomObject hair = new RoomObject("hair", "Haar", "Haare", "Haarbüschel", "", "Der Barbier muss da gewesen sein.", "Ich mache mir Sorgen wegen der Hygiene.", null, 0);

    //021 Küche
    static RoomObject latch = new RoomObject("latch", "Riegel", "", "Der Riegel verschließt die Tür nach Süden.", "Der Riegel kann verwendet werden, das Mitnehmen gestaltet sich schwieriger.", null, 21);
    static RoomObject pot = new RoomObject("pot", "Topf", "Kessel", "", "Braun und eintönig köchelt ein Eintopf da drin schon ewig vor sich hin.", "Zu schwer. Zu schmutzig.", null, 0);

    //022 Wachkantine

    // endregion

    //SCHLOSS BAUEN: Loot und Raumobjekte hinzufügen, Räume in 3D-Array anordnen
    public static void addLoot(){
        dorm002.loot.add(BuildItems.alche202);
        office010.loot.add(BuildItems.alche501); office010.loot.add(BuildItems.scrollDoom);
        pantry011.loot.add(BuildItems.bag011); pantry011.loot.add(BuildItems.alche101); pantry011.loot.add(BuildItems.alche201);
        mess022.loot.add(BuildItems.alche102);
    }
    public static void addRoomObjects(){
        jail000.objects.add(guard); jail000.objects.add(dummyKey); jail000.objects.add(bars); jail000.objects.add(cell);
        jail000.objects.add(cot); jail000.objects.add(bucket); jail000.objects.add(door); jail000.objects.add(table);
        jail000.objects.add(candleClock); jail000.objects.add(playingCards); jail000.objects.add(tankardAndBowl);

        dungeon000.objects.add(guard2); dungeon000.objects.add(candleClock); dungeon000.objects.add(cell);
        dungeon000.objects.add(bars); dungeon000.objects.add(cot); dungeon000.objects.add(playingCards);
        dungeon000.objects.add(bucket); dungeon000.objects.add(door); dungeon000.objects.add(table);
        dungeon000.objects.add(tankardAndBowl2);

        dorm002.objects.add(earth); dorm002.objects.add(rocks);

        office010.objects.add(sword); office010.objects.add(bat); office010.objects.add(shield); office010.objects.add(armor);

        pantry011.objects.add(sausage); pantry011.objects.add(ham); pantry011.objects.add(beer); pantry011.objects.add(wine);
        pantry011.objects.add(bread); pantry011.objects.add(cheese); pantry011.objects.add(pickles);

        ante001.objects.add(gate); ante001.objects.add(padlock);

        bath020.objects.add(tub); bath020.objects.add(water); bath020.objects.add(hair);

        kitchen021.objects.add(latch); kitchen021.objects.add(pot);
    }
    public static void buildCastle() {

        // UG [z][y][x]
        castle[0][2][0] = bath020;      castle[0][2][1] = kitchen021;   castle[0][2][2] = mess022;
        castle[0][1][0] = office010;    castle[0][1][1] = pantry011;    castle[0][1][2] = dorm012;
        castle[0][0][0] = jail000;      castle[0][0][1] = ante001;      castle[0][0][2] = dorm002;

        // EG [z][y][x]
        castle[1][2][0] = room120;      castle[1][2][1] = room121;      castle[1][2][2] = room122;
        castle[1][1][0] = room110;      castle[1][1][1] = room111;      castle[1][1][2] = room112;
        castle[1][0][0] = room100;      castle[1][0][1] = room101;      castle[1][0][2] = room102;

        // OG [z][y][x]
        castle[2][2][0] = room220;      castle[2][2][1] = room221;      castle[2][2][2] = room222;
        castle[2][1][0] = room210;      castle[2][1][1] = room211;      castle[2][1][2] = room212;
        castle[2][0][0] = room200;      castle[2][0][1] = room201;      castle[2][0][2] = room202;
    }
    public static void checkRooms(){
        // Dreifach verschachtelte For-Schleife, um alle Räume im 3D-Array durchzugehen:
        for (Room[][] a : BuildCastle.castle) {          // Stockwerke im Schloss
            for (Room[] b : a) {                         // Raumzeilen im Stockwerk
                for (Room r : b) {                       // Räume in Raumzeile
                    if (r == null)                       // Absturzursache abfangen
                        continue;
                    // Code
                }
            }
        }
    }
}