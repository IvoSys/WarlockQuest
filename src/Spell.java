import java.util.Random;

public abstract class Spell {

    Random rnd = new Random();

    protected int id;                       //Für Sortierung
    protected String name;
    protected String desc;
    protected String textWhenLearned;
    protected int str;
    protected int dur;
    protected int mpCost;
    protected boolean aoe;
    protected boolean onDemon = false;
    protected String noMana = "Der Zauber schlägt fehl – Maleficarius verfügt nicht über ausreichend Mana.";

    public Spell() {}

    public static void learnOnTake(String nameSpell) {              //Zauber lernen, wenn Schriftrolle NEHMEN
        Spell toLearn = null;
        for (Spell s : BuildItems.freeSpells) {
            if (s.name.equals(nameSpell)) {
                toLearn = s;
                break;
            }
        }
        if (toLearn == null) {
            System.out.println("DEBUG: Zauber nicht gefunden.");
        } else {
            Player.spellbook.add(toLearn);
            System.out.println("Du brichst das Siegel, rollst das Pergament auseinander und beginnst zu lesen.");
            System.out.println("Du prägst dir die erforderlichen Gesten ein und übst sie, bis sie sitzen.");
            System.out.println("Dann überträgst du die Formel auf eine neue Seite deines Zauberbuchs.");
            System.out.println("Die Schriftrolle verbrennt unter deinen Fingern und du lernst den Zauber \"" + toLearn.name + "\".");
        }
        sortSpells();
    }
    public static void learnOnUse(String nameScroll) {              //Zauber lernen, wenn Schriftrolle VERWENDEN
        Spellscroll toUse = null;
        Spell toLearn = null;

        for (Item i : Player.inv) {
            if (i instanceof Spellscroll && i.name.toLowerCase().equals(nameScroll)) {
                toUse = (Spellscroll) i;
                break;
            }
        }
        if (toUse == null) {
            System.out.println("DEBUG: Schriftrolle nicht gefunden.");
        } else {
            for (Spell s : BuildItems.freeSpells) {
                if (s.name.equals(toUse.nameSpell)) {
                    toLearn = s;
                    break;
                }
            }
            if (toLearn == null) {
                System.out.println("DEBUG: Zauber nicht gefunden.");
            } else {
                Player.spellbook.add(toLearn);
                Player.inv.remove(toUse);
                System.out.println("Du brichst das Siegel, rollst das Pergament auseinander und beginnst zu lesen.");
                System.out.println("Du prägst dir die erforderlichen Gesten ein und übst sie, bis sie sitzen.");
                System.out.println("Dann überträgst du die Formel auf eine neue Seite deines Zauberbuchs.");
                System.out.println("Die Schriftrolle verbrennt unter deinen Fingern und du lernst den Zauber \"" + toLearn.name + "\".");
            }
        }
        sortSpells();
    }
    public static void sortSpells() {
        Spell temp;
        boolean changed;

        do {
            changed = false;
            for (int i = 0; i < (Player.spellbook.size()-1); i++){
                if (Player.spellbook.get(i).id > Player.spellbook.get(i+1).id){
                    temp = Player.spellbook.get(i);
                    Player.spellbook.set(i, Player.spellbook.get(i+1));
                    Player.spellbook.set(i+1, temp);
                    changed = true;
                }
            }
        } while (changed);
    }

    public void cast(int enemyIndex) { }     // Single target
    public void cast() { }                   // AOE

    public void tick(Enemy e) { }            // Verzögerte Wirkung setzt bei betroffenem Gegner ein
    public void ironMaiden(Enemy e) { }
    public void explode(Enemy e) { }
    public void reap(Enemy e) { }

}

class Bloodletting extends Spell{
    static float savageBonus = 1.3f;

    public Bloodletting() {
        id = 1;
        name = "Aderlass";
        desc = "Opfert Lebenspunkte deines Dämons, um deine Manareserven aufzufüllen. \nDer Dämon wird außerdem wütend und verursacht in dieser Runde höheren Schaden.";
        textWhenLearned = "Du erlernst den Zauber \"Aderlass\".";
        str = Player.spellpower;
        mpCost = 0;
        aoe = false;
        onDemon = true;
    }

    @Override
    public void cast() {
        int mpRestored = str;
        Battle.demon.hp -= str;
        if (Battle.demon.hp <= 0) {
            mpRestored += Battle.demon.hp;
            Battle.demon.hp = 0;
            Battle.demon.ko = true;
        } else {
            Battle.demon.savage =  true;
        }

        Player.mp += mpRestored;
        if (Player.mp > Player.mpMax) {
            Player.mp = Player.mpMax;
        }
        System.out.println("Maleficarius opfert " + mpRestored + " HP seines Dämons und erzeugt daraus " + mpRestored + " MP.");
        if (Battle.demon.ko) {
            System.out.println(Battle.demon.name + " überlebt den Lebensentzug nicht.");
        } else {
            System.out.println(Battle.demon.name + " ist wütend.");
        }
    }
}


class Doom extends Spell {

    public Doom() {
        id = 5;
        name = "Untergang";
        desc = "Verflucht einen Gegner, sodass er über mehrere Runden hinweg stetig ansteigenden Schaden erleidet.";
        textWhenLearned = "Du erlernst den Zauber \"Untergang\".";
        str = Player.spellpower;
        dur = 4;
        mpCost = 15;
        aoe = false;
    }

    public void cast(int enemyIndex) {
        Enemy target = Player.room.encounter.enemyTeam.get(enemyIndex);

        if (Player.applyMpCost(mpCost)) {
            target.doomed = true;
            target.counterDoom = dur;
            System.out.printf("Maleficarius belegt %s mit dem Fluch \"%s\". \n", target.name, name);

        } else {
            System.out.println(noMana);
        }
    }

    @Override
    public void tick(Enemy e) {
        if (e.counterDoom == dur) {
            e.counterDoom--;
            System.out.printf("Der Fluch \"%s\" baut sich auf. \n", name);
        } else {
            System.out.printf("Der Fluch \"%s\" wirkt: ", name);
            e.applyDmg(str * (dur - e.counterDoom));        // Tick 1: 0; Tick 2: 10; Tick 3: 20; Tick 4: 30
            e.counterDoom--;
            if (e.counterDoom <= 0) {
                e.doomed = false;
                if (!e.ko)
                    System.out.printf("%s hat den Fluch \"%s\" überlebt. \n", e.name, name);
            }
        }
    }
}

class IronMaiden extends Spell {

    public IronMaiden() {
        name = "Eiserne Jungfrau";
        desc = "Verflucht alle Gegner, sodass sie sich selbst verletzen, wenn sie deinem Dämon Schaden zufügen.";
        textWhenLearned = "Du erlernst den Zauber \"Eiserne Jungfrau\".";
        str = Player.spellpower;
        dur = 5;
        mpCost = 10;
        aoe = false;
    }

    public void cast(int enemyIndex) {
        Enemy target = Player.room.encounter.enemyTeam.get(enemyIndex);

        if (Player.applyMpCost(mpCost)) {
            target.inIronMaiden = true;
            target.counterIronMaiden = dur;
            System.out.printf("Maleficarius belegt %s mit dem Fluch \"%s\". \n", target.name, name);

        } else {
            System.out.println(noMana);
        }
    }

    @Override
    public void tick(Enemy e) {
        e.counterIronMaiden--;
        if (e.counterIronMaiden <= 0) {
            e.inIronMaiden = false;
            if (!e.ko)
                System.out.printf("Der Fluch \"%s\" auf %s klingt ab. \n", name, e.name);
        }
    }
}

class Lifeline extends Spell {

    public Lifeline() {
        id = 3;
        name = "Lebenslinie";
        desc = "Spannt ein magisches Band zwischen deinem Dämon und einem Gegner. \nIn den folgenden Runden geht vor jeder Aktion dieses Gegners \nLebenskraft von ihm auf deinen Dämon über.";
        textWhenLearned = "Du erlernst den Zauber \"Lebenslinie\".";
        str = Player.spellpower/2;
        dur = 3;
        mpCost = 10;
        aoe = false;
    }

    @Override
    public void cast(int enemyIndex) {
        if (Player.applyMpCost(mpCost)) {
            Enemy target = Player.room.encounter.enemyTeam.get(enemyIndex);

            target.lifelined = true;
            target.counterlifeline = dur;

            System.out.printf("Maleficarius knüpft ein magisches Band zwischen %s und %s. \n", target.name, Battle.demon.name);
        } else {
            System.out.println(noMana);
        }
    }

    @Override
    public void tick(Enemy e) {
        int hpRestored = rnd.nextInt(str+1) + str;                      // Bei 10 Spellpower dmg 5–10
        e.hp -= hpRestored;
        if (e.hp <= 0) {
            hpRestored += e.hp;
            e.die();
        }
        e.counterlifeline--;
        if (e.counterlifeline == 0) {
            e.lifelined = false;
        }
        Battle.demon.applyHeal(hpRestored);

        System.out.printf("Über die Lebenslinie fließen %d HP von %s zu %s. \n", hpRestored, e.name, Battle.demon.name);
        if (e.ko)
            System.out.println(e.name + " verwelkt unter der Blutmagie, das Leben wurde vollständig entzogen.");
        if (!e.ko && !e.lifelined) {
            System.out.println("Die Lebenslinie erlischt.");
        }

    }
}

class RaiseUndead extends Spell {
    // Code
}

class Soulreaper extends Spell {

    public Soulreaper() {
        id = 2;
        name = "Seelendieb";
        desc = "Kann auf einen Gegner gewirkt werden, um nach seiner Seele zu greifen. \nStirbt dieser Gegner bis zum Ende dieser Runde, wird seine Seele in Mana umgewandelt.";
        textWhenLearned = "Du erlernst den Zauber \"Seelendieb\".";
        str = Player.spellpower * 2;
        mpCost = 0;
        aoe = false;
    }

    @Override
    public void cast(int enemyIndex) {
        Enemy target = Player.room.encounter.enemyTeam.get(enemyIndex);

        if (Player.applyMpCost(mpCost)) {
            target.soulGrabbed = true;
            System.out.println("Ein ätherisches Band spannt sich zwischen Maleficarius' ausgestreckter Hand und " + target.name + ".");
        } else {
            System.out.println(noMana);
        }
    }

    @Override
    public void reap (Enemy e) {
        e.soulGrabbed = false;
        Player.mp += str;
        if (Player.mp > Player.mpMax)
            Player.mp = Player.mpMax;
        System.out.printf("Maleficarius stiehlt die Seele von %s und fühlt sich um %d MP erfrischt.\n", e.name, str);
    }

}

class ViciousSeed extends Spell {

    public ViciousSeed() {
        id = 4;
        name = "Üble Saat";
        desc = "Pflanzt einen Keim in einem Gegner ein, der nach Ablauf der Dauer \noder mit Tod des Gegners aufplatzt und bei allen Gegnern Schaden verursacht.";
        textWhenLearned = "Du erlernst den Zauber \"Üble Saat\".";
        str = Player.spellpower / 2;
        dur = 3;
        mpCost = 10;
        aoe = false;
    }

    @Override
    public void cast(int enemyIndex) {
        Enemy target = Player.room.encounter.enemyTeam.get(enemyIndex);

        if (Player.applyMpCost(mpCost)) {
            target.carriesVSeed = true;
            target.counterVSeed = dur;
            System.out.printf("Maleficarius pflanzt einen Keim des Übels in %s, der in %d Runden aufspringen wird. \n", target.name, dur);
        } else {
            System.out.println(noMana);
        }
    }

    @Override
    public void tick(Enemy e) {
        e.counterVSeed--;
        if (e.counterVSeed <= 0) {
            explode(e);
        } else
            System.out.println("Die üble Saat in " + e.name + " keimt …");
    }

    @Override
    public void explode(Enemy e) {
        e.carriesVSeed = false;
        System.out.println("Der Keim des Übels in " + e.name + " platzt auf:");
        for (Enemy f : Player.room.encounter.enemyTeam) {
            if (!f.ko) {
                System.out.print("\t");
                f.applyDmg(rnd.nextInt(Player.spellpower + 1) + str);
            }
        }
    }
}

