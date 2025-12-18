import processing.core.PApplet;

    public class Ryuoka extends PApplet {

        int cellSize = 80;

        public static void main(String[] args) {
            PApplet.main("Ryuoka");
        }

        @Override
        public void settings() {
            size(800, 800);
        }

        @Override
        public void draw() {
            background(255);

            int startX = width / 2 - (cellSize * 4);
            int startY = height / 2 - (cellSize * 4);

            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {

                    int x = startX + col * cellSize;
                    int y = startY + row * cellSize;

                    boolean black = (row + col) % 2 == 1;

                    if (mouseX >= x && mouseX < x + cellSize &&
                            mouseY >= y && mouseY < y + cellSize) {
                        fill(0, 150, 255);
                    } else {
                        if (black) fill(80);
                        else fill(220);
                    }

                    square(x, y, cellSize);
                }
            }
        }
    }
