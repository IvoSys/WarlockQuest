public class Format {

    static String indent = "   ";                      // drei Spaces Einzug
    static int lineWidth = 90;
    static int menuWidth = 50 + indent.length();

    public static void printText(String text){                      // String wird übergeben
        String[] paragraphs = text.split("\n");          // String wird an Zeilenumbrüchen in Array aus Absätzen aufgeteilt
        for (String paragraph : paragraphs) {
            String[] words = paragraph.split("\\s+");             // String wird an Leerzeichen in Array aus Wörtern aufgeteilt
            StringBuilder line = new StringBuilder(indent);
            for (String word : words) {                                 // Für jedes Wort im Array prüfen:
                if ((line.length() + 1 + word.length() > lineWidth)) {  // Passt es noch in die Zeile, samt Leerzeichen?
                    System.out.println(line);                           // Wenn nicht, Zeile ausgeben
                    line = new StringBuilder(indent);                   // und neue Zeile anfangen
                }
                if (line.length() > indent.length()) {                  // Wenn schon etwas in der Zeile steht,
                    line.append(" ");                                   // dann Leerzeichen anfügen und
                }
                line.append(word);                                      // nächstes Wort anhängen
            }
            if (line.length() > indent.length()) {                      // Letzte Zeile ausgeben, wenn noch etwas übrig
                System.out.println(line);
            }
        }
    }
    public static void printDaimon(String comment){
        String[] paragraphs = comment.split("\n");
        boolean firstWord = true;
        for (String paragraph : paragraphs) {
            String[] words = paragraph.split("\\s+");
            StringBuilder line = new StringBuilder(indent + "DAIMON: \"");  // Erste Zeile mit >DAIMON: "< anfangen
            for (String word : words) {
                if ((line.length() + 1 + word.length() > lineWidth)) {
                    System.out.println(line);
                    line = new StringBuilder(indent);
                }
                if (line.length() > indent.length() && !firstWord) {
                    line.append(" ");
                }
                line.append(word);
                firstWord = false;
            }
            if (line.length() > indent.length()) {                      // Letzte Zeile mit >"< abschließen
                System.out.println(line + "\"");
            }
        }
    }

    public static void printMenuHeader(String header){
        System.out.print(indent);
        System.out.print("=".repeat(((menuWidth - header.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(header.toUpperCase());
        System.out.print(" ");
        System.out.print("=".repeat(((menuWidth - header.length()) / 2) - 1));
        if (header.length() % 2 == 0)
            System.out.print("=");
        System.out.println();
    }
    public static void printMenuSubHeader(String subHeader){
        System.out.print(indent);
        System.out.print("-".repeat(((menuWidth - subHeader.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(subHeader.toUpperCase());
        System.out.print(" ");
        System.out.print("-".repeat(((menuWidth - subHeader.length()) / 2) - 1));
        if (subHeader.length() % 2 == 0)
            System.out.print("-");
        System.out.println();
    }
    public static void printMenuDivider(String character){
        System.out.print(indent);
        System.out.println(character.repeat(menuWidth));
    }
    public static void printMenuFooter(){
        System.out.print(indent);
        System.out.println("=".repeat(menuWidth));
    }

    public static void printLineHeader(String header){
        System.out.print(indent);
        System.out.print("=".repeat(((lineWidth - indent.length() - header.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(header.toUpperCase());
        System.out.print(" ");
        System.out.print("=".repeat(((lineWidth - indent.length() - header.length()) / 2) - 1));
        if (header.length() % 2 == 0)
            System.out.print("=");
        System.out.println();
    }
    public static void printLineSubHeader(String subHeader){
        System.out.print(indent);
        System.out.print("-".repeat(((lineWidth - indent.length() - subHeader.length()) / 2) - 1));
        System.out.print(" ");
        System.out.print(subHeader.toUpperCase());
        System.out.print(" ");
        System.out.print("-".repeat(((lineWidth - indent.length() - subHeader.length()) / 2) - 1));
        if (subHeader.length() % 2 == 0)
            System.out.print("-");
        System.out.println();
    }
    public static void printLineDivider(String character){
        System.out.print(indent);
        System.out.println(character.repeat(lineWidth - indent.length()));
    }
    public static void printLineFooter(){
        System.out.print(indent);
        System.out.println("=".repeat(lineWidth - indent.length()));
    }

    public static void printCentered(String text){
        System.out.print(indent);
        System.out.print(" ".repeat((lineWidth - indent.length() - text.length()) / 2));
        System.out.print(text);
        System.out.println();
    }


}
