import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BuildItems {

    //BESCHWÖRUNGSFORMELN
    static Evocation evoc01 = new Evocation("evoc01", "Beschwörungsformel des Gehörnten", "Schriftrolle", Riddles.riddleDem01, null, "Minotauros", "Die \"Pflastersteine\" sind die Tasten auf der Tastatur.");
    static Evocation evoc02 = new Evocation("evoc02", "Beschwörungsformel der Entflammten", "Schriftrolle", Riddles.riddleDem02, null, "Efreet", "Das Feuer verzehrt sich nach seiner Meisterin.");
    static Evocation evoc03 = new Evocation("evoc03", "Beschwörungsformel des Abgründigen", "Schriftrolle", Riddles.riddleDem03, null, "Abaddon", "Fahre mit dem Finger über den Tintenklecks");

    //DÄMONEN
    static Minotauros dem01 = new Minotauros();
    static Efreet dem02 = new Efreet();
    static Abaddon dem03 = new Abaddon();
    static Demon[] allDem = {dem01, dem02, dem03};
    static List<Demon> freeDem = new ArrayList<>(Arrays.asList(allDem));

    //ALCHEMIEZUTATEN
    //Weiß, Katalysator             ab Stockwerk 2 für neue Trankstufe in Betracht ziehen
    //static Ingredience alche01 = new Ingredience("", "", "", "", 10);
    //static Ingredience alche02 = new Ingredience("", "", "", "", 10);
    //Rot, ergibt Heiltränke
    static Ingredience alche101 = new Ingredience("alche101", "Molchauge", "Kugel", "Feine Blutgefäße ziehen sich in unruhigen Fäden durch den Augapfel.", "In einem Einmachglas schwimmt eine einzelne glitschige Kugel. ", "DAIMON: \"Die Würste lässt er hängen, aber das Molchauge hat er schneller in den dürren Fingern, als der Lurch blinzelt.\"", 1);
    static Ingredience alche102 = new Ingredience("alche102", "Glutorchidee", "Blümchen", "Rein dem Aussehen nach wird diese empfindliche Blüte ihrem Namen gerecht.", "Die langen Tische sind spartanisch gedeckt, nur auf einem lässt ein Blümchen in einem halbvollen Wassergals den Kopf hängen.", null, 1);
    static Ingredience alche103 = new Ingredience("alche103", "Fliegenpilz", "Pilz", "Dieses gefährliche Gewächs zu entgiften und gar zu einem Trank zu verbrauen, \nsollte einem Meisteralchemisten vorbehalten sein. Wie dir.", null, null, 1);
    static Ingredience alche104 = new Ingredience("alche104", "Marienkäferflügel", "", "Zart durchscheinende Häutchen, noch verbunden mit einer gepunkteten Chitinschicht.", null, null, 1);
    static Ingredience alche105 = new Ingredience("alche105", "Sperlingszunge", "", "", null, null, 1);
    static Ingredience alche106 = new Ingredience("alche106", "Rosenblüten", "Blüten", "Für sinnliches Badevergnügen.", null, null, 1);
    static Ingredience alche107 = new Ingredience("alche107", "Tollwurm", "Wurm", "Furia infernalis! Ein rostrotes und, in falschen Händen, hochgiftiges Insekt.", null, null, 1);
    static Ingredience alche108 = new Ingredience("alche108", "Radieschen", "Rotes", "Raphanus sativus. Diese kleinen Wurzelknollen entfalten mitunter einen scharfen Geschmack. \nBreit verfügbar und günstig, dennoch für einfache Tränke geeignet.", null, null, 1);
    static Ingredience alche109 = new Ingredience("alche109", "Apfel", "Frucht", "Malus domestica, die leuchtend rote Frucht der Erkenntnis.", null, null, 1);
    //Blau, ergibt Manatränke
    static Ingredience alche201 = new Ingredience("alche201", "Mondbeeren", "Beeren", "Eisblaue Früchte, die den Geist erfrischen.", "In einer Schale ist eine Handvoll hellblaue Beeren übrig. ", null, 2);
    static Ingredience alche202 = new Ingredience("alche202", "Mitternachtskraut", "Kraut", "Fahlblaue Blätter, die sich lieber dem Mondlicht als der Sonne zuwenden. \nGeschätzt von denjenigen, die Nachts wach bleiben müssen.", null, null, 2);
    static Ingredience alche203 = new Ingredience("alche203", "Eisenhut", "Kraut", "Eine Blüte wie ein blauer Helm.", null, null, 2);
    //Gelb, frei (Wiederbelebung?)
    //gelb static Ingredience alche301 = new Ingredience("alche301", "", "", "", 3);
    //gelb static Ingredience alche302 = new Ingredience("alche302", "", "", "", 3);
    //Grün, frei
    //grün static Ingredience alche401 = new Ingredience("alche401", "", "", "", 4);
    //grün static Ingredience alche402 = new Ingredience("alche402", "", "", "", 4);
    //Schwarz, ergibt Level-up-Tränke
    static Ingredience alche501 = new Ingredience("alche501", "Maluswurzel", "Wurzel", "Das gewundene dunkle Wurzelwerk der Crassula ovata.", null, null, 5);
    static Ingredience alche502 = new Ingredience("alche502", "Tollkirsche", "", "In falschen Händen tödlich.", null, null, 5);

    //TRÄNKE
    static Item potHealth1 = new Healthpotion("potHealth1", "Heiltrank", "", "Ein rot strahlender Trank, stellt 80 HP wiederher.", 80, 11);
    static Item potHealth2 = new Healthpotion("potHealth2", "Starker Heiltrank", "", "Ein rot strahlender Trank, der sich \nlauwarm anfühlt. Stellt 120 HP wiederher.", 120, 110);
    static Item potHealth3 = new Healthpotion("potHealth3", "Mächtiger Heiltrank", "", "Ein rot strahlender Trank, in dem goldene \nPartikel umherwirbeln. Stellt 250 HP wiederher.", 250, 1100);
    static Item potMana1 = new Manapotion("potMana1", "Manatrank", "", "Ein blau schimmernder Trank, stellt 40 MP wiederher.", 40, 22);
    static Item potMana2 = new Manapotion("potMana2", "Starker Manatrank", "", "Ein blau schimmernder Trank, der sich angenehm \nkühl anfühlt. Stellt 60 MP wiederher.", 60, 220);
    static Item potMana3 = new Manapotion("potMana3", "Mächtiger Manatrank", "", "Ein blau schimmernder Trank, in dem silberne \nPartikel umherwirbeln. Stellt 125 MP wiederher.", 125, 2200);
    //static Item potYellow1 = new ItemPotion("", "Gelber Trank", "", "", 30, 33);
    //static Item potGreen1 = new ItemPotion("", "Grüner Trank", "", "", 30, 44);
    static Item potLevelUp = new Levelpotion("potLevelUp", "Trank des Abgrunds", "", "Ein tiefschwarzer Trank. \nDas Elixir ist so perfekt schwarz, dass die kugelrunde Flasche unnatürlich formlos erscheint, wie ein blinder Fleck in deinem Sichtfeld. \nSie nimmt den Blick gefangen, und nach einer Weile verfestigt \nsich das Gefühl, dass irgendetwas zurückstarrt. ", 55);

    //SCHRIFTROLLEN
    static Spellscroll scrollBloodletting = new Spellscroll("scrollBloodletting", "Zauberschriftrolle des Aderlasses", "", "Diese Schriftrolle lehrt verbotene Blutmagie.", null, null, "Aderlass");
    static Spellscroll scrollDoom = new Spellscroll("scrollDoom", "Zauberschriftrolle des Untergangs", "", "Diese Schriftrolle lehrt einen furchtbaren Fluch.", null, null, "Untergang");
    static Spellscroll scrollIronMaiden = new Spellscroll("scrollIronMaiden", "Zauberschriftrolle der eisernen Jungfrau", "", "Diese Schriftrolle lehrt einen furchtbaren Fluch.", null, null, "Eiserne Jungfrau");
    static Spellscroll scrollLifeline = new Spellscroll("scrollLifeline", "Zauberschriftrolle der Lebenslinie", "", "Diese Schriftrolle lehrt verbotene Blutmagie.", null, null, "Lebenslinie");
    static Spellscroll scrollSoulreaper = new Spellscroll("scrollSoulreaper", "Zauberschriftrolle des Seelendiebes", "", "Diese Schriftrolle lehrt finstere Hexerei.", null, null, "Seelendieb");
    static Spellscroll scrollViciousSeed = new Spellscroll("scrollViciousSeed", "Zauberschriftrolle der üblen Saat", "", "Diese Schriftrolle lehrt finstere Hexerei.", null, null, "Üble Saat");

    //ZAUBER
    static Spell bloodletting = new Bloodletting();
    static Spell doom = new Doom();
    static Spell ironMaiden = new IronMaiden();
    static Spell lifeline = new Lifeline();
    static Spell soulreaper = new Soulreaper();
    static Spell viciousSeed = new ViciousSeed();

    static Spell[] allSpells = {bloodletting, soulreaper, lifeline, viciousSeed, doom};
    static ArrayList<Spell> freeSpells = new ArrayList<>(Arrays.asList(allSpells));

    //General Items
    static GeneralItem bag011 = new GeneralItem("bag011", "Schriftrollenbehälter", "Behälter", "Eine verschließbare Röhre aus Leder, in der Maleficarius seine Schriftrollen transportiert.", "Ein dir wohlbekannter Schriftrollenbehälter wurde achtlos in die Ecke geworfen.", null, 0, -1);

    //Core-Items
    static CoreItem bookBlackArts = new CoreItem("bookBlackArts", "\"Die schwarzen Künste\"", Descriptions.bookBlackArtsDesc);
    static CoreItem bookSpells = new CoreItem("bookSpells", "Zauberbuch", "Ein gelbseitiger Foliant, in dem Maleficarius erlernte Flüche und Hexereien verzeichnet. Nutze sie IM KAMPF gegen MP:");
    static CoreItem bookCodex = new CoreItem("bookCodex", "Codex infernalis", "Ein schwarzes Nachschlagewerk zu den dir dienenden Dämonen, gebunden in mysteriöses Leder:");
    static CoreItem bagAlche = new CoreItem("bagAlche", "Alchemiebeutel", "Ein samtener Beutel, in dem Maleficarius all seine alchemistischen Substanzen aufbewahrt. Braue Tränke aus diesen Zutaten:");
    static CoreItem bagPotions = new CoreItem("bagPotions", "Trankgurt", "Ein System aus Lederriemen, mit denen Maleficarius gefüllte Trankfläschchen am Gürtel befestigt. Nutze sie AUSSERHALB des Kampfes:");

    //Schlüssel
    static PuzzleItem key000 = new PuzzleItem("key000", "Zellenschlüssel", "Schlüssel", "Ein rostiger Klumpen von Schlüssel.", null, null, -1, 0);
    static Key key012 = new Key("key012", "Kerkerschlüssel", "Schlüssel", "Der Schlüssel zum Kerker … und AUS dem Kerker.", null, null, 12, 0);

    //Puzzle-Item
    static PuzzleItem bread = new PuzzleItem("bread", "Brot", "Brot", "Eine Scheibe fluffiges Brot mit knuspernder Kruste. Malzig im Geschmack und reich an Ballaststoffen.", null, null, 0, 12);
    static PuzzleItem cheese = new PuzzleItem("cheese", "Käse", "Käse", "Eine Scheibe nussig-cremiger Bergkäse. Vollmundig und sehr nahrhaft.", null, null, 0, 12);
    static PuzzleItem cheeseBread = new PuzzleItem("cheeseBread", "Käsebrot", "", "Bestechend einfach und beinahe perfekt.", null, null, 0, 13);
    static PuzzleItem pickle = new PuzzleItem("pickle", "Essiggurke", "Essiggurken", "Süß-sauer eingelegt mit Senfkörnern und Dill. Rundet geschmacklich so einiges gelungen ab.", null, null, 0, 13);
    static PuzzleItem sandwich = new PuzzleItem("sandwich", "Käsebrot mit Essiggurke", "Käsebrot mit Essiggurke", "Ein herzhaft-würziges Käsebrot mit Essiggurke. Eine ideale Zwischenmahlzeit.", null, null, 0, 0);    // roomID 0, da Item in Dialog verwendet
    static PuzzleItem rock = new PuzzleItem("rock", "Stein", "Steine", "Es ist ein Stein.", null, null, 0, 0);
    static PuzzleItem gold = new PuzzleItem("gold", "Goldklumpen", "", "Alchemistisch betrachtet wertlos.", null, null, 0, 0);

    //Startitems
    public static void giveStartItems() {
        Player.inventory.add(bookBlackArts);
        Player.inventory.add(bookSpells);
        Player.inventory.add(bookCodex);
        Player.inventory.add(bagPotions);
        Player.inventory.add(bagAlche);
    }
}