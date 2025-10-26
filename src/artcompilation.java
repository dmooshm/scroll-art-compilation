public class artcompilation {

    public static final int MOUSE_WIDTH = 9;
    public static final int MOUSE_HEIGHT = 9;
    public static final int BOAT_WIDTH = 34;
    public static final int BOAT_HEIGHT = 10;
    
    static char[][] getMouse() {

        char[][] mouseimg = new char[MOUSE_WIDTH][MOUSE_HEIGHT]; 

        for (int y = 0; y < MOUSE_HEIGHT; y++) {
            for (int x = 0; x < MOUSE_WIDTH; x++) {
                mouseimg [y][x] = ' ';
            }
        }

        mouseimg[8][2] = '^';
        mouseimg[8][6] = '^';
        mouseimg[7][2] = '/';
        mouseimg[7][3] = '/';
        mouseimg[7][4] = '-';
        mouseimg[7][5] = '\\';
        mouseimg[7][6] = '\\';
        mouseimg[6][2] = '(';
        mouseimg[6][3] = '-';
        mouseimg[6][4] = '╥';
        mouseimg[6][5] = '-';
        mouseimg[6][6] = ')';
        mouseimg[6][3] = '-';
        mouseimg[6][4] = '╥';
        mouseimg[6][5] = '-';
        mouseimg[5][0] = '^';
        mouseimg[5][3] = '-';
        mouseimg[5][4] = '╥';
        mouseimg[5][5] = '-';
        mouseimg[5][8] = '^';
        mouseimg[4][0] = '/';
        mouseimg[4][1] = '(';
        mouseimg[4][7] = ')';
        mouseimg[4][8] = '\\';
        mouseimg[3][3] = '/';
        mouseimg[3][5] = '\\';
        mouseimg[2][2] = '(';
        mouseimg[2][3] = '@';
        mouseimg[2][4] = '^';
        mouseimg[2][5] = '@';
        mouseimg[2][6] = ')';
        mouseimg[1][2] = '●';
        mouseimg[1][3] = '-';
        mouseimg[1][4] = '-';
        mouseimg[1][5] = '-';
        mouseimg[1][6] = '●';

        return mouseimg;

    }

    static char[][] getBoat() {

        char[][] boatimg = new char[BOAT_WIDTH][BOAT_HEIGHT]; 

        for (int y = 0; y < BOAT_HEIGHT; y++) {
            for (int x = 0; x < BOAT_WIDTH; x++) {
                boatimg [y][x] = ' ';
            }
        }

        boatimg[8][2] = '^';
        boatimg[8][6] = '^';
        boatimg[7][2] = '/';
        boatimg[7][3] = '/';
        boatimg[7][4] = '-';
        boatimg[7][5] = '\\';
        boatimg[7][6] = '\\';
        boatimg[6][2] = '(';
        boatimg[6][3] = '-';
        boatimg[6][4] = '╥';
        boatimg[6][5] = '-';
        boatimg[6][6] = ')';
        boatimg[6][3] = '-';
        boatimg[6][4] = '╥';
        boatimg[6][5] = '-';
        boatimg[5][0] = '^';
        boatimg[5][3] = '-';
        boatimg[5][4] = '╥';
        boatimg[5][5] = '-';
        boatimg[5][8] = '^';
        boatimg[4][0] = '/';
        boatimg[4][1] = '(';
        boatimg[4][7] = ')';
        boatimg[4][8] = '\\';
        boatimg[3][3] = '/';
        boatimg[3][5] = '\\';
        boatimg[2][2] = '(';
        boatimg[2][3] = '@';
        boatimg[2][4] = '^';
        boatimg[2][5] = '@';
        boatimg[2][6] = ')';
        boatimg[1][2] = '●';
        boatimg[1][3] = '-';
        boatimg[1][4] = '-';
        boatimg[1][5] = '-';
        boatimg[1][6] = '●';

        return boatimg;

    }

}

