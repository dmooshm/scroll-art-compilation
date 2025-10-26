public class artcompilation {

    public static final int MOUSE_WIDTH = 9;
    public static final int MOUSE_HEIGHT = 9;
    public static final int BOAT_WIDTH = 34;
    public static final int BOAT_HEIGHT = 10;
    public static final int BURGER_WIDTH = 13;
    public static final int BURGER_HEIGHT = 13;
    
    static char[][] getMouse() { //khairi's mouse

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

    static char[][] getBoat() { //david porres' boat

        char[][] boatimg = new char[BOAT_HEIGHT][BOAT_WIDTH]; 

        for (int y = 0; y < BOAT_HEIGHT; y++) {
            for (int x = 0; x < BOAT_WIDTH; x++) {
                boatimg [y][x] = ' ';
            }
        }

        boatimg[0][15] = '|';
        boatimg[0][16] = '_';
        boatimg[0][17] = '_';
        boatimg[0][18] = '_';
        boatimg[0][19] = '|';
        boatimg[1][4] = '*';
        boatimg[1][15] = '|';
        boatimg[1][16] = '_';
        boatimg[1][17] = '_';
        boatimg[1][18] = '_';
        boatimg[1][19] = '|';
        boatimg[1][21] = '|';
        boatimg[1][22] = '\\';
        boatimg[1][26] = '*';
        boatimg[1][28] = '*';
        boatimg[2][3] = '*';
        boatimg[2][9] = '_';
        boatimg[2][10] = '_';
        boatimg[2][11] = '|';
        boatimg[2][12] = '_';
        boatimg[2][13] = '_';
        boatimg[2][15] = '|';
        boatimg[2][16] = '_';
        boatimg[2][17] = '_';
        boatimg[2][18] = '_';
        boatimg[2][19] = '|';
        boatimg[2][21] = '|';
        boatimg[2][23] = '\\';
        boatimg[2][27] = '*';
        boatimg[3][5] = '*';
        boatimg[3][9] = '|';
        boatimg[3][10] = 'o';
        boatimg[3][11] = '_';
        boatimg[3][12] = '_';
        boatimg[3][13] = '|';
        boatimg[3][15] = '|';
        boatimg[3][16] = '_';
        boatimg[3][17] = '_';
        boatimg[3][18] = '_';
        boatimg[3][19] = '|';
        boatimg[3][21] = '|';
        boatimg[3][22] = 'o';
        boatimg[3][24] = '\\';
        boatimg[4][9] = '|';
        boatimg[4][10] = '_';
        boatimg[4][11] = '_';
        boatimg[4][12] = '_';
        boatimg[4][13] = '|';
        boatimg[4][15] = '|';
        boatimg[4][16] = '_';
        boatimg[4][17] = '_';
        boatimg[4][18] = '_';
        boatimg[4][19] = '|';
        boatimg[4][21] = '|';
        boatimg[4][22] = '_';
        boatimg[4][23] = '_';
        boatimg[4][24] = 'o';
        boatimg[4][25] = '\\';
        boatimg[5][1] = '^';
        boatimg[5][2] = '^';
        boatimg[5][8] = '_';
        boatimg[5][9] = '|';
        boatimg[5][10] = '_';
        boatimg[5][11] = '_';
        boatimg[5][12] = '_';
        boatimg[5][13] = '|';
        boatimg[5][17] = '|';
        boatimg[5][21] = '|';
        boatimg[5][30] = '^';
        boatimg[5][31] = '^';
        boatimg[5][32] = '^';
        boatimg[6][2] = '^';
        boatimg[6][3] = '^';
        boatimg[6][4] = '^';
        boatimg[6][7] = '/';
        boatimg[6][8] = '.';
        boatimg[6][9] = '.';
        boatimg[6][10] = '.';
        boatimg[6][11] = '\\';
        boatimg[6][12] = '_';
        boatimg[6][13] = '_';
        boatimg[6][14] = '_';
        boatimg[6][15] = '|';
        boatimg[6][16] = '_';
        boatimg[6][17] = '|';
        boatimg[6][18] = '_';
        boatimg[6][19] = '_';
        boatimg[6][20] = '_';
        boatimg[6][21] = '|';
        boatimg[6][22] = '_';
        boatimg[6][23] = '_';
        boatimg[6][24] = '_';
        boatimg[6][25] = '_';
        boatimg[6][26] = '\\';
        boatimg[6][27] = '_';
        boatimg[6][28] = '/';
        boatimg[6][32] = '^';
        boatimg[6][33] = '^';
        boatimg[7][0] = '~';
        boatimg[7][1] = '~';
        boatimg[7][2] = '~';
        boatimg[7][3] = '~';
        boatimg[7][4] = '~';
        boatimg[7][5] = '~';
        boatimg[7][6] = '~';
        boatimg[7][7] = '\\';
        boatimg[7][11] = 'o';
        boatimg[7][13] = '*';
        boatimg[7][15] = 'o';
        boatimg[7][17] = '*';
        boatimg[7][19] = '*';
        boatimg[7][21] = 'o';
        boatimg[7][23] = 'o';
        boatimg[7][26] = '/';
        boatimg[7][27] = '~';
        boatimg[7][28] = '~';
        boatimg[7][29] = '~';
        boatimg[7][30] = '~';
        boatimg[7][31] = '~';
        boatimg[7][32] = '~';
        boatimg[7][33] = '~';
        boatimg[8][17] = '^';
        boatimg[8][18] = '^';
        boatimg[8][19] = '^';
        boatimg[8][20] = '^';
        boatimg[8][21] = '^';
        boatimg[8][22] = '^';
        boatimg[8][23] = '^';
        boatimg[9][3] = '^';
        boatimg[9][4] = '^';
        boatimg[9][5] = '^';
        boatimg[9][11] = '^';
        boatimg[9][12] = '^';
        boatimg[9][13] = '^';
        boatimg[9][27] = '^';
        boatimg[9][28] = '^';
        boatimg[9][29] = '^';

        return boatimg;

    }

    static char[][] getBurger() { //brendan's burger

        char[][] burgerimg = new char[BURGER_WIDTH][BURGER_HEIGHT]; 

        for (int y = 0; y < BURGER_HEIGHT; y++) {
            for (int x = 0; x < BURGER_WIDTH; x++) {
                burgerimg [y][x] = ' ';
            }
        }

        burgerimg[1][3] = '-'; 
        burgerimg[1][4] = '-'; 
        burgerimg[1][5] = '-'; 
        burgerimg[1][6] = '-';
        burgerimg[1][7] = '-'; 
        burgerimg[1][8] = '-'; 
        burgerimg[1][9] = '-'; 
        burgerimg[1][10] = '-';
        burgerimg[2][2] = '/'; 
        burgerimg[2][11] = '\\';
        burgerimg[3][1] = '/'; 
        burgerimg[3][12] = '\\';
        burgerimg[4][1] = '|';
        burgerimg[4][2] = '-'; 
        burgerimg[4][3] = '-'; 
        burgerimg[4][4] = '-'; 
        burgerimg[4][5] = '-';
        burgerimg[4][6] = '-'; 
        burgerimg[4][7] = '-'; 
        burgerimg[4][8] = '-'; 
        burgerimg[4][9] = '-';
        burgerimg[4][10] = '-'; 
        burgerimg[4][11] = '-'; 
        burgerimg[4][12] = '|';
        burgerimg[6][1] = '/'; 
        burgerimg[6][2] = '\\'; 
        burgerimg[6][3] = '/'; 
        burgerimg[6][4] = '\\';
        burgerimg[6][5] = '/'; 
        burgerimg[6][6] = '\\'; 
        burgerimg[6][7] = '/'; 
        burgerimg[6][8] = '\\';
        burgerimg[6][9] = '/'; 
        burgerimg[6][10] = '\\'; 
        burgerimg[6][11] = '/'; 
        burgerimg[6][12] = '\\';
        burgerimg[7][2] = '-'; 
        burgerimg[7][3] = '-'; 
        burgerimg[7][4] = '-'; 
        burgerimg[7][5] = '-';
        burgerimg[7][6] = '-'; 
        burgerimg[7][7] = '-'; 
        burgerimg[7][8] = '-'; 
        burgerimg[7][9] = '-';
        burgerimg[7][10] = '-'; 
        burgerimg[7][11] = '-';
        burgerimg[8][1] = '<'; 
        burgerimg[8][12] = '>';
        burgerimg[9][2] = '-'; 
        burgerimg[9][3] = '-'; 
        burgerimg[9][4] = '-'; 
        burgerimg[9][5] = '-';
        burgerimg[9][6] = '-'; 
        burgerimg[9][7] = '-'; 
        burgerimg[9][8] = '-'; 
        burgerimg[9][9] = '-';
        burgerimg[9][10] = '-'; 
        burgerimg[9][11] = '-';
        burgerimg[10][2] = '-'; 
        burgerimg[10][3] = '-'; 
        burgerimg[10][4] = '-'; 
        burgerimg[10][5] = '-';
        burgerimg[10][6] = '-'; 
        burgerimg[10][7] = '-'; 
        burgerimg[10][8] = '-'; 
        burgerimg[10][9] = '-';
        burgerimg[10][10] = '-'; 
        burgerimg[10][11] = '-';
        burgerimg[11][1] = '|'; 
        burgerimg[11][12] = '|';
        burgerimg[12][1] = '|';
        burgerimg[12][2] = '-'; 
        burgerimg[12][3] = '-'; 
        burgerimg[12][4] = '-'; 
        burgerimg[12][5] = '-';
        burgerimg[12][6] = '-'; 
        burgerimg[12][7] = '-'; 
        burgerimg[12][8] = '-'; 
        burgerimg[12][9] = '-';
        burgerimg[12][10] = '-'; 
        burgerimg[12][11] = '-'; 
        burgerimg[12][12] = '|';

        return burgerimg;

    }

}

