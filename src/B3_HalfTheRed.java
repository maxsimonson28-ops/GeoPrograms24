public class B3_HalfTheRed extends World {
    public int red;
    public int blue;
    public int green;

    public int dinosaur;

    public void go() {
        plane.loadBackGround("striped bass.jpeg");


        for (int y = 1; y < 510; y = y + 1) {
            for (int x = 1; x < 1000; x = x + 1) {
                plane.teleport(x, y);
                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();

                //plane.teleport(x * 2, y * 2);
                //plane.setPixelColor(y / 2, red, 0);
                //plane.teleport(x * 2 + 1, y * 2 + 1);
                //if (250 > red && red > 240 && green > 150 && green < 200 && blue > 68 && blue < 100) {
                    //plane.setPixelColor(255, 0, 0);
                //} else ;
              //  {
                    plane.setPixelColor(red/2, green, blue );
                    //plane.teleport(x * 2 + 1, y * 2);
                    //plane.setPixelColor(y / 2, red / 4, 200);
                    //plane.teleport(x * 2, y * 2 + 1);
                    //plane.setPixelColor(red, (blue + green) / 2, blue);


                }
            }
        }

        }

    //}
