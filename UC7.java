public class UC7 {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public String[] getPattern() {
            return pattern;
        }

        public char getCharacter() {
            return character;
        }
    }

    public static CharacterPatternMap createO() {
        String[] pattern = {
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
        return new CharacterPatternMap('O', pattern);
    }

    public static CharacterPatternMap createP() {
        String[] pattern = {
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        };
        return new CharacterPatternMap('P', pattern);
    }

    public static CharacterPatternMap createS() {
        String[] pattern = {
                " ***** ",
                "*     *",
                "*      ",
                " ***** ",
                "      *",
                "*     *",
                " ***** "
        };
        return new CharacterPatternMap('S', pattern);
    }

    public static void main(String[] args) {

        CharacterPatternMap[] word = {
                createO(),
                createO(),
                createP(),
                createS()
        };

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (CharacterPatternMap cp : word) {
                line.append(cp.getPattern()[row]).append("  ");
            }

            System.out.println(line.toString());
        }
    }
}