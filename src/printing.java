import java.util.Random;

public class printing {

    static final int WIDTH = terminalwidth.getTerminalWidth() - 1;
    static final Random rand = new Random();

    public static void main(String[] args) throws InterruptedException {
        // long startTime = System.currentTimeMillis();
        // int iterations = 0;
        char[][] nextRows = new char[34][WIDTH]; // store upcoming rows
        for (int i = 0; i < nextRows.length; i++) {
            nextRows[i] = emptyRow();
        }

        char[] prevRow = nextRows[0];
        while (true) {
            // At each column on the top row, 1% chance to add a new image
            for (int x = 0; x < WIDTH - 34; x += 34) {
                if (isBlank(prevRow, x) && rand.nextDouble() < 0.08) {
                    loadNextRowsWithImage(nextRows, x);
                }
            }
            // Print and remove the top row
            System.out.println(new String(nextRows[0]));
            prevRow = nextRows[0];
            // Shift all rows up
            shiftRowsUp(nextRows);
            Thread.sleep(100); // Delay in ms
            // long time = System.currentTimeMillis() - startTime;
            // iterations++;
        }
    }

    private static boolean isBlank(char[] prevRow, int x) {
        for (int i = x; i < x + 34; i++) {
            if (prevRow[i] != ' ') {
                return false;
            }
        }
        return true;
    }

    private static void loadNextRowsWithImage(char[][] nextRows, int x) {
        AsciiArt boat = new AsciiArt(artcompilation.getBoat());
        boat.switchRowsAndCols();
        AsciiArt[] images = { new AsciiArt(artcompilation.getBurger()), new AsciiArt(artcompilation.getMouse()), new AsciiArt(artcompilation.getBoat())};
        AsciiArt art = images[rand.nextInt(images.length)];
        AsciiArt widestArt = AsciiArt.getWidestArt(images);
        art.resize(widestArt.width);

        for (int iy = 0; iy < art.height; iy++) { // height
            for (int ix = 0; ix < art.width; ix++) { // widrth
                nextRows[iy][x + ix] = art.img[iy][ix];
            }
        }
    }

    static void shiftRowsUp(char[][] nextRows) {
        for (int i = 1; i < nextRows.length; i++) {
            nextRows[i - 1] = nextRows[i];
        }
        nextRows[nextRows.length - 1] = emptyRow();
    }

    static char[] emptyRow() {
        char[] row = new char[WIDTH];
        for (int i = 0; i < WIDTH; i++) {
            row[i] = ' ';
        }
        return row;
    }

}
